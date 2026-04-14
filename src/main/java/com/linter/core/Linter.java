package com.linter.core;

import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.linter.report.Reporter;
import com.linter.api.Issue;
import com.linter.api.Rule;

import java.nio.file.*;
import java.util.*;

public class Linter {
    private final List<Rule> rules;
    private final Reporter reporter;

    public Linter(List<Rule> rules, Reporter reporter) {
        this.rules = rules;
        this.reporter = reporter;
    }

    public void run(Path path) {
        try (var files = Files.walk(path)) {
            files.filter(f -> f.toString().endsWith(".java"))
                    .forEach(this::analyzeFile);
        } catch (Exception e) {
            System.err.println("Ошибка при чтении файлов: " + e.getMessage());
        }
    }

    private void analyzeFile(Path file) {
        try {
            CompilationUnit cu = StaticJavaParser.parse(file);
            List<Issue> issues = new ArrayList<>();

            cu.walk(node -> {
                for (Rule rule : rules) {
                    rule.check(node, issues);
                }
            });

            if (!issues.isEmpty()) {
                reporter.report(file.getFileName().toString(), issues);
            }
        } catch (Exception e) {
            System.err.println("Не удалось проанализировать файл " + file + ": " + e.getMessage());
        }
    }
}