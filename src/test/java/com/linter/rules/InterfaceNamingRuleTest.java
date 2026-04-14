package com.linter.rules;

import com.github.javaparser.StaticJavaParser;
import com.linter.api.Issue;
import com.linter.rules.NoMagicNumbersRule;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class InterfaceNamingRuleTest {
    @Test
    void testInvalidInterfaceName() {
        var rule = new InterfaceNamingRule();
        var issues = new ArrayList<Issue>();
        var cu = StaticJavaParser.parse("interface MyService {}");

        cu.walk(node -> rule.check(node, issues));

        assertEquals(1, issues.size());
    }
}