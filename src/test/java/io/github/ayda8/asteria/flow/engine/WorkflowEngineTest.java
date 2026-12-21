package io.github.ayda8.asteria.flow.engine;

import io.github.ayda8.asteria.flow.workflow.Workflow;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class WorkflowEngineTest {
    @Test void executesInOrder() {
        var flow = Workflow.builder("demo")
                .step("trim", v -> ((String) v).trim())
                .step("upper", v -> ((String) v).toUpperCase())
                .build();
        var result = new WorkflowEngine().execute(flow, " asteria ");
        assertTrue(result.successful());
        assertEquals("ASTERIA", result.output());
        assertEquals(java.util.List.of("trim", "upper"), result.completedSteps());
    }

    @Test void stopsAtFailure() {
        var flow = Workflow.builder("demo")
                .step("first", v -> "ok")
                .step("fail", v -> { throw new IllegalStateException("boom"); })
                .step("skip", v -> fail("must not execute"))
                .build();
        var result = new WorkflowEngine().execute(flow, null);
        assertEquals(WorkflowResult.Status.FAILED, result.status());
        assertEquals("fail", result.failedStep());
        assertEquals("ok", result.output());
        assertEquals(java.util.List.of("first"), result.completedSteps());
        assertInstanceOf(IllegalStateException.class, result.error());
    }

    @Test void validatesWorkflows() {
        assertThrows(IllegalStateException.class, () -> Workflow.builder("empty").build());
        assertThrows(IllegalArgumentException.class, () -> Workflow.builder("x")
                .step("same", v -> v).step("same", v -> v));
        assertThrows(IllegalArgumentException.class, () -> Workflow.builder(" "));
    }

    @Test void exposesImmutableSteps() {
        var flow = Workflow.builder("demo").step("one", v -> v).build();
        assertThrows(UnsupportedOperationException.class, () -> flow.steps().clear());
    }
}
