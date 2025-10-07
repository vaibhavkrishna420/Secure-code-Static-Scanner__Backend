package com.example.scanner.model;

import jakarta.validation.constraints.NotBlank;

public class ScanTextRequest {
    @NotBlank
    private String language; // JAVA, PYTHON, C, CPP
    @NotBlank
    private String code;
    private String filename;

    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getFilename() { return filename; }
    public void setFilename(String filename) { this.filename = filename; }
}
