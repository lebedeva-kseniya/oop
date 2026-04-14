package com.linter.api;

public class Issue {
    private final String ruleName;
    private final String message;
    private final int line;

    public Issue(String ruleName, String message, int line) {
        this.ruleName = ruleName;
        this.message = message;
        this.line = line;
    }

    public String getMessage() {
        return message;
    }

    public String getRuleName() {
        return ruleName;
    }

    public int getLine() {
        return line;
    }

    @Override
    public String toString() {
        return String.format("[%s] Line %d: %s", ruleName, line, message);
    }
}