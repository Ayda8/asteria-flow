package io.github.ayda8.asteria.flow.engine;

import io.github.ayda8.asteria.flow.workflow.Workflow;
import java.util.ArrayList;
import java.util.Objects;

/** Executes tasks in declaration order and stops at the first exception. */
public final class WorkflowEngine {
    public WorkflowResult execute(Workflow workflow, Object input) {
        Objects.requireNonNull(workflow, "workflow");
        Object current = input;
        var completed = new ArrayList<String>();
        for (var step : workflow.steps()) {
            try {
                current = step.task().execute(current);
                completed.add(step.name());
            } catch (Exception error) {
                return new WorkflowResult(WorkflowResult.Status.FAILED, current, completed, step.name(), error);
            }
        }
        return new WorkflowResult(WorkflowResult.Status.SUCCESS, current, completed, null, null);
    }
}
