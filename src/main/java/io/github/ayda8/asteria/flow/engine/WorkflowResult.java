package io.github.ayda8.asteria.flow.engine;

import java.util.List;
import java.util.Objects;

/** Immutable execution outcome. A failed result retains the last successful value. */
public record WorkflowResult(Status status, Object output, List<String> completedSteps, String failedStep, Exception error) {
    public enum Status { SUCCESS, FAILED }
    public WorkflowResult {
        Objects.requireNonNull(status, "status");
        completedSteps = List.copyOf(completedSteps);
        if (status == Status.SUCCESS && (failedStep != null || error != null)) {
            throw new IllegalArgumentException("Successful results cannot contain a failure");
        }
        if (status == Status.FAILED && (failedStep == null || error == null)) {
            throw new IllegalArgumentException("Failed results require the failed step and exception");
        }
    }
    public boolean successful() { return status == Status.SUCCESS; }
}
