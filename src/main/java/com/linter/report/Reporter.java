package com.linter.report;

import com.linter.api.Issue;
import java.util.List;

public interface Reporter {
    void report(String fileName, List<Issue> issues);
    int getIssueCount();
}