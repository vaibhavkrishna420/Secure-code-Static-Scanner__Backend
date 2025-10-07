package com.example.scanner.model;

import com.example.scanner.util.Severity;

public class Issue {
    private String filePath;
    private int line;
    private String ruleId;
    private String cwe;
    private String message;
    private String snippet;
    private Severity severity;

    public Issue() {}

    public Issue(String filePath, int line, String ruleId, String cwe, String message, String snippet, Severity severity) {
        this.filePath = filePath;
        this.line = line;
        this.ruleId = ruleId;
        this.cwe = cwe;
        this.message = message;
        this.snippet = snippet;
        this.severity = severity;
    }

    public String getFilePath() { return filePath; }
    public void setFilePath(String filePath) { this.filePath = filePath; }

    public int getLine() { return line; }
    public void setLine(int line) { this.line = line; }

    public String getRuleId() { return ruleId; }
    public void setRuleId(String ruleId) { this.ruleId = ruleId; }

    public String getCwe() { return cwe; }
    public void setCwe(String cwe) { this.cwe = cwe; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getSnippet() { return snippet; }
    public void setSnippet(String snippet) { this.snippet = snippet; }

    public Severity getSeverity() { return severity; }
    public void setSeverity(Severity severity) { this.severity = severity; }
}
