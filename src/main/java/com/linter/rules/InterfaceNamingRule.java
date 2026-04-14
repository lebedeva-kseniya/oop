package com.linter.rules;

import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.linter.api.Issue;
import com.linter.api.Rule;

import java.util.List;

public class InterfaceNamingRule implements Rule {
    @Override
    public void check(Node node, List<Issue> issues) {
        if (node instanceof ClassOrInterfaceDeclaration declaration) {
            if (declaration.isInterface()) {
                String name = declaration.getNameAsString();
                if (!name.matches("^I[A-Z].*")) {
                    issues.add(new Issue("InterfaceNaming",
                            "Интерфейс '" + name + "' должен начинаться с буквы 'I' (например, IService).",
                            declaration.getBegin().map(p -> p.line).orElse(0)));
                }
            }
        }
    }
}