package com.linter.rules;

import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.linter.api.Issue;
import com.linter.api.Rule;

import java.util.List;

public class MethodParameterCountRule implements Rule {
    private final int maxParameters;

    public MethodParameterCountRule(int maxParameters) {
        this.maxParameters = maxParameters;
    }

    @Override
    public void check(Node node, List<Issue> issues) {
        if (node instanceof MethodDeclaration method) {
            int paramCount = method.getParameters().size();
            if (paramCount > maxParameters) {
                issues.add(new Issue("MethodParameterCount",
                        "Слишком много параметров: " + paramCount + " (макс. " + maxParameters + ")",
                        method.getBegin().map(p -> p.line).orElse(0)));
            }
        }
    }
}