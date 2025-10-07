package com.example.scanner.model;

import java.util.List;

import com.example.scanner.util.Language;
import com.example.scanner.util.Severity;

public class Rule {
    private String id;
    private Language language;
    private String description;
    private Severity severity;
    private String cwe;
    private List<String> patterns; // regex patterns
    private String recommendedFix;
    private List<String> references;

    public Rule() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public Language getLanguage() { return language; }
    public void setLanguage(Language language) { this.language = language; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Severity getSeverity() { return severity; }
    public void setSeverity(Severity severity) { this.severity = severity; }

    public String getCwe() { return cwe; }
    public void setCwe(String cwe) { this.cwe = cwe; }

    public List<String> getPatterns() { return patterns; }
    public void setPatterns(List<String> patterns) { this.patterns = patterns; }

    public String getRecommendedFix() { return recommendedFix; }
    public void setRecommendedFix(String recommendedFix) { this.recommendedFix = recommendedFix; }

    public List<String> getReferences() { return references; }
    public void setReferences(List<String> references) { this.references = references; }
}
