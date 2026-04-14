package com.linter.rules;

import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.expr.IntegerLiteralExpr;
import com.linter.api.Issue;
import com.linter.api.Rule;

import java.util.List;

public class NoMagicNumbersRule implements Rule {
    @Override
    public void check(Node node, List<Issue> issues) {
        if (node instanceof IntegerLiteralExpr) {
            int value = ((IntegerLiteralExpr) node).asInt();
            if (Math.abs(value) > 1) {
                issues.add(new Issue("NoMagicNumbers", "Найдено магическое число: " + value,
                        node.getRange().map(r -> r.begin.line).orElse(0)));
            }
        }
    }
}