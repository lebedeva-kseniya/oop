package com.linter.api;

import com.github.javaparser.ast.Node;

import java.util.List;

public interface Rule {
    void check(Node node, List<Issue> issues);
}