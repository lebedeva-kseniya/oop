package com.linter.rules;

import com.github.javaparser.StaticJavaParser;
import com.linter.api.Issue;
import com.linter.rules.NoMagicNumbersRule;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class MethodParameterCountRuleTest {
    @Test
    void testTooManyParameters() {
        var rule = new MethodParameterCountRule(3); // лимит 3
        var issues = new ArrayList<Issue>();
        var cu = StaticJavaParser.parse("class A { void open(int a, int b, int c, int d) {} }");

        cu.walk(node -> rule.check(node, issues));

        assertEquals(1, issues.size());
        assertTrue(issues.get(0).getMessage().contains("4"));
    }
}