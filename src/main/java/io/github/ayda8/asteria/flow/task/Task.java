package io.github.ayda8.asteria.flow.task;

/** A named unit of work that receives and returns a value. */
@FunctionalInterface
public interface Task {
    Object execute(Object input) throws Exception;
}
