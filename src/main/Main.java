package main;

import com.linter.api.Rule;
import com.linter.core.Linter;
import com.linter.rules.*;
import com.linter.report.ConsoleReporter;

import java.util.List;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        ConsoleReporter reporter = new ConsoleReporter();

        List<Rule> activeRules = List.of(
                new NoMagicNumbersRule(),
                new MethodParameterCountRule(5),
                new EmptyCatchBlockRule(),
                new InterfaceNamingRule(),
                new AvoidSystemOutRule()
        );

        Linter linter = new Linter(activeRules, reporter);

        System.out.println("Анализ запущен...");

        Path projectPath = Path.of("./src/main/java");
        linter.run(projectPath);

        System.out.println("Анализ завершен. Ошибок найдено: " + reporter.getIssueCount());
    }
}
