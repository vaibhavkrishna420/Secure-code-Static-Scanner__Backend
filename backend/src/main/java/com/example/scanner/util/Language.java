package com.example.scanner.util;

public enum Language {
    JAVA, PYTHON, C, CPP;

    public static Language fromFileName(String filename) {
        String lower = filename.toLowerCase();
        if (lower.endsWith(".java")) return JAVA;
        if (lower.endsWith(".py")) return PYTHON;
        if (lower.endsWith(".c")) return C;
        if (lower.endsWith(".cpp") || lower.endsWith(".cc") || lower.endsWith(".cxx") ||
            lower.endsWith(".hpp") || lower.endsWith(".h")) return CPP;
        return null;
    }
}
