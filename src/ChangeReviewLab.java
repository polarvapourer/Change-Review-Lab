// @Author: Ibrahim Bashir
// @Date: 27 November 2026
// @Version: 1.0.0
// This program simulates human and AI code edits to test how reliably it can identify who made each edit and whether the edit changed the program’s behaviour.

import java.util.List;
import java.util.function.Function;
import java.util.function.IntPredicate;

public class ChangeReviewLab {
    enum Origin { HUMAN, AI, UNKNOWN }

    // actualOrigin is the answer key. recordedOrigin is the evidence available.
    record Scenario(String name, boolean inEditor, Origin actualOrigin,
                    Origin recordedOrigin, IntPredicate editedRule) {}

    static boolean originalRule(int submissions) {
        return submissions <= 2;
    }

    static boolean formattedRule(int submissions) {
        return submissions
                <= 2;
    }

    static boolean stricterRule(int submissions) {
        return submissions < 2;
    }

    static Origin guessFromLocation(Scenario scenario) {
        return scenario.inEditor() ? Origin.HUMAN : Origin.AI;
    }

    static void reportAttribution(String method, List<Scenario> scenarios,
                                  Function<Scenario, Origin> predict) {
        int correct = 0;
        int wrong = 0;
        int unknown = 0;

        System.out.println(method);
        for (Scenario scenario : scenarios) {
            Origin prediction = predict.apply(scenario);
            if (prediction == Origin.UNKNOWN) {
                unknown++;
            } else if (prediction == scenario.actualOrigin()) {
                correct++;
            } else {
                wrong++;
            }
            System.out.printf("  %s: predicted %s, actual %s%n",
                    scenario.name(), prediction, scenario.actualOrigin());
        }
        System.out.printf("  Correct: %d | Wrong: %d | Unknown: %d%n%n",
                correct, wrong, unknown);
    }

    public static void main(String[] args) {
        List<Scenario> scenarios = List.of(
                new Scenario("Human formats in editor", true,
                        Origin.HUMAN, Origin.HUMAN, ChangeReviewLab::formattedRule),
                new Scenario("Human runs external formatter", false,
                        Origin.HUMAN, Origin.UNKNOWN, ChangeReviewLab::formattedRule),
                new Scenario("AI edits in editor, no record", true,
                        Origin.AI, Origin.UNKNOWN, ChangeReviewLab::stricterRule),
                new Scenario("Same AI edit, with a record", true,
                        Origin.AI, Origin.UNKNOWN, ChangeReviewLab::stricterRule)
        );

        reportAttribution("Location only", scenarios, ChangeReviewLab::guessFromLocation);
        reportAttribution("Recorded evidence only", scenarios, Scenario::recordedOrigin);

        System.out.println("Behaviour checks");
        for (Scenario scenario : scenarios) {
            boolean changed = false;

            // Exactly two submissions is where <= and < differ.
            for (int submissions : new int[] {0, 1, 2, 3}) {
                boolean before = originalRule(submissions);
                boolean after = scenario.editedRule().test(submissions);
                if (before != after) {
                    changed = true;
                    System.out.printf("  %s: %d submissions, %s -> %s%n",
                            scenario.name(), submissions, before, after);
                }
            }

            if (!changed) {
                System.out.printf("  %s: no difference on these inputs%n", scenario.name());
            }
        }
    }
}