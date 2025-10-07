package com.example.scanner.model;

import java.util.ArrayList;
import java.util.List;

public class ScanResult {
    private int filesScanned;
    private int totalIssues;
    private List<Issue> issues = new ArrayList<>();

    public int getFilesScanned() { return filesScanned; }
    public void setFilesScanned(int filesScanned) { this.filesScanned = filesScanned; }

    public int getTotalIssues() { return totalIssues; }
    public void setTotalIssues(int totalIssues) { this.totalIssues = totalIssues; }

    public List<Issue> getIssues() { return issues; }
    public void setIssues(List<Issue> issues) { this.issues = issues; }
}
