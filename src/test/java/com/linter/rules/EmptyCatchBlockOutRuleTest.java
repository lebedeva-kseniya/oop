package com.linter.rules;

import com.github.javaparser.StaticJavaParser;
import com.linter.api.Issue;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class EmptyCatchBlockOutRuleTest {
    @Test
    void testEmptyCatchFound() {
        var rule = new EmptyCatchBlockRule();
        var issues = new ArrayList<Issue>();
        var cu = StaticJavaParser.parse("class A { void m() { try {} catch(Exception e) {} } }");

        cu.walk(node -> rule.check(node, issues));

        assertFalse(issues.isEmpty());
    }
}