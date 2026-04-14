package com.linter.report;

import com.linter.api.Issue;
import java.util.List;

public class ConsoleReporter implements Reporter {
    private int totalIssues = 0;

    @Override
    public void report(String fileName, List<Issue> issues) {
        System.out.println("\nФайл: " + fileName);
        for (Issue issue : issues) {
            System.out.println("  " + issue);
            totalIssues++;
        }
    }

    @Override
    public int getIssueCount() {
        return totalIssues;
    }
}