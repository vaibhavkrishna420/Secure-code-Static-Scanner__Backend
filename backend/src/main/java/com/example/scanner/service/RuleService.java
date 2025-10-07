package com.example.scanner.service;

import com.example.scanner.model.Rule;
import com.example.scanner.util.Language;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.*;

@Service
public class RuleService {

    private final Map<Language, List<Rule>> rulesByLang = new EnumMap<>(Language.class);
    private final ObjectMapper mapper = new ObjectMapper();

    @PostConstruct
    public void load() {
        loadRulesFor(Language.JAVA, "/rules/java.json");
        loadRulesFor(Language.PYTHON, "/rules/python.json");
        loadRulesFor(Language.C, "/rules/c.json");
        loadRulesFor(Language.CPP, "/rules/cpp.json");
    }

    private void loadRulesFor(Language lang, String resourcePath) {
        try (InputStream is = getClass().getResourceAsStream(resourcePath)) {
            if (is == null) { rulesByLang.put(lang, Collections.emptyList()); return; }
            List<Rule> list = mapper.readValue(is, new TypeReference<List<Rule>>(){});
            // Ensure Language is set from file name if missing
            for (Rule r : list) {
                if (r.getLanguage() == null) r.setLanguage(lang);
            }
            rulesByLang.put(lang, list);
        } catch (Exception e) {
            e.printStackTrace();
            rulesByLang.put(lang, Collections.emptyList());
        }
    }

    public List<Rule> getRules(Language lang) {
        return rulesByLang.getOrDefault(lang, Collections.emptyList());
    }
}
