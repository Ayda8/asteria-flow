package io.github.ayda8.asteria.flow.workflow;

import io.github.ayda8.asteria.flow.task.Task;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Immutable sequence of named steps. */
public final class Workflow {
    public record Step(String name, Task task) {
        public Step {
            if (name == null || name.isBlank()) throw new IllegalArgumentException("Step name is required");
            Objects.requireNonNull(task, "task");
        }
    }

    private final String name;
    private final List<Step> steps;

    private Workflow(String name, List<Step> steps) {
        this.name = name;
        this.steps = List.copyOf(steps);
    }

    public String name() { return name; }
    public List<Step> steps() { return steps; }

    public static Builder builder(String name) { return new Builder(name); }

    public static final class Builder {
        private final String name;
        private final List<Step> steps = new ArrayList<>();
        private Builder(String name) {
            if (name == null || name.isBlank()) throw new IllegalArgumentException("Workflow name is required");
            this.name = name;
        }
        public Builder step(String name, Task task) {
            if (steps.stream().anyMatch(step -> step.name().equals(name))) {
                throw new IllegalArgumentException("Duplicate step name: " + name);
            }
            steps.add(new Step(name, task));
            return this;
        }
        public Workflow build() {
            if (steps.isEmpty()) throw new IllegalStateException("Workflow requires at least one step");
            return new Workflow(name, steps);
        }
    }
}
