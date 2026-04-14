package com.linter.rules;

import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.stmt.CatchClause;
import com.linter.api.Issue;
import com.linter.api.Rule;

import java.util.List;

public class EmptyCatchBlockRule implements Rule {
    @Override
    public void check(Node node, List<Issue> issues) {
        if (node instanceof CatchClause catchClause) {
            if (catchClause.getBody().getStatements().isEmpty()) {
                issues.add(new Issue("EmptyCatchBlock",
                        "Пустой блок catch подавляет ошибки. Добавьте логирование или обработку.",
                        catchClause.getBegin().map(p -> p.line).orElse(0)));
            }
        }
    }
}