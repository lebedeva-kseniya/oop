package com.linter.rules;

import com.github.javaparser.StaticJavaParser;
import com.linter.api.Issue;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class NoMagicNumbersRuleTest {
    @Test
    void testMagicNumberFound() {
        var rule = new NoMagicNumbersRule();
        var issues = new ArrayList<Issue>();
        var cu = StaticJavaParser.parse("class A { int x = 42; }");

        cu.walk(node -> rule.check(node, issues));

        assertEquals(1, issues.size());
        assertTrue(issues.get(0).getMessage().contains("42"));
    }
}