package com.linter.rules;

import com.github.javaparser.StaticJavaParser;
import com.linter.api.Issue;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class AvoidSystemOutRuleTest {
    @Test
    void testSystemOutFound() {
        var rule = new AvoidSystemOutRule();
        var issues = new ArrayList<Issue>();
        var cu = StaticJavaParser.parse("class A { void m() { System.out.println(\"Hi\"); } }");

        cu.walk(node -> rule.check(node, issues));

        assertEquals(1, issues.size());
    }
}