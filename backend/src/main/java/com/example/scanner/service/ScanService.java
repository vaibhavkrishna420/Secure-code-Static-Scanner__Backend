package com.example.scanner.service;

import com.example.scanner.model.Issue;
import com.example.scanner.model.Rule;
import com.example.scanner.model.ScanResult;
import com.example.scanner.util.Language;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

@Service
public class ScanService {

    private final RuleService ruleService;

    public ScanService(RuleService ruleService) {
        this.ruleService = ruleService;
    }

    public ScanResult scanText(Language language, String code, String filename) {
        ScanResult result = new ScanResult();
        if (StringUtils.isBlank(filename)) filename = "snippet." + language.name().toLowerCase();
        result.setFilesScanned(1);
        result.getIssues().addAll(findIssues(language, code, filename));
        result.setTotalIssues(result.getIssues().size());
        return result;
    }

    public ScanResult scanZip(MultipartFile file) throws IOException {
        ScanResult result = new ScanResult();
        if (file == null || file.isEmpty()) return result;

        Map<String, String> files = unzipFiles(file.getInputStream());
        int fileCount = 0;
        List<Issue> all = new ArrayList<>();

        for (Map.Entry<String, String> entry : files.entrySet()) {
            Language lang = Language.fromFileName(entry.getKey());
            if (lang == null) continue;
            fileCount++;
            all.addAll(findIssues(lang, entry.getValue(), entry.getKey()));
        }
        result.setFilesScanned(fileCount);
        result.setTotalIssues(all.size());
        result.setIssues(all);
        return result;
    }

    private List<Issue> findIssues(Language language, String code, String filePath) {
        List<Issue> issues = new ArrayList<>();
        List<Rule> rules = ruleService.getRules(language);
        String[] lines = code.split("\r?\n", -1);

        for (Rule rule : rules) {
            for (String pat : rule.getPatterns()) {
                Pattern p = Pattern.compile(pat);
                for (int i = 0; i < lines.length; i++) {
                    Matcher m = p.matcher(lines[i]);
                    if (m.find()) {
                        String snippet = lines[i].trim();
                        issues.add(new Issue(
                            filePath, i + 1, rule.getId(), rule.getCwe(),
                            rule.getDescription(), snippet, rule.getSeverity()
                        ));
                    }
                }
            }
        }
        return issues;
    }

    private Map<String, String> unzipFiles(InputStream is) throws IOException {
        Map<String, String> map = new HashMap<>();
        try (ZipInputStream zis = new ZipInputStream(new BufferedInputStream(is))) {
            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                if (entry.isDirectory()) continue;
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                zis.transferTo(baos);
                String content = baos.toString(StandardCharsets.UTF_8);
                map.put(entry.getName(), content);
            }
        }
        return map;
    }
}
