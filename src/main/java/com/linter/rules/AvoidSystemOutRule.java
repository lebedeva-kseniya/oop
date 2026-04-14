package com.linter.rules;

import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.expr.MethodCallExpr;
import com.linter.api.Issue;
import com.linter.api.Rule;

import java.util.List;

public class AvoidSystemOutRule implements Rule {
    @Override
    public void check(Node node, List<Issue> issues) {
        if (node instanceof MethodCallExpr call) {
            boolean isSystemOut = call.getScope()
                    .map(scope -> scope.toString().equals("System.out") || scope.toString().equals("System.err"))
                    .orElse(false);

            if (isSystemOut) {
                issues.add(new Issue("AvoidSystemOut",
                        "Используйте логгер вместо прямого вывода в консоль (System.out/err).",
                        call.getBegin().map(p -> p.line).orElse(0)));
            }
        }
    }
}