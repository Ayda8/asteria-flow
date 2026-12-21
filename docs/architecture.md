# Architecture — v0.1

Asteria Flow is a synchronous, in-process, sequential workflow engine.

- `Task`: functional interface representing a step.
- `Workflow`: immutable list of uniquely named steps.
- `WorkflowEngine`: executes steps in order, passing each result to the next.
- `WorkflowResult`: success or failure, output, completed steps, and failure details.

On failure, execution stops at the first thrown `Exception`. Previously completed side effects are **not rolled back**.

No automatic retry, parallelism, timeout, cancellation, persistence or distributed scheduling exists in v0.1. The initial Object-based step contract is intentionally minimal; introducing typed steps is a future design discussion.
