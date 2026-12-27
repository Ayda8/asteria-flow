# Asteria Flow 🌌

**Composable tools for reliable Java applications.**

Asteria Flow is an **experimental Java 21** library for synchronous, in-process task pipelines. It is **not yet published** to Maven Central.

## Why?

Applications often need small, ordered task pipelines without the overhead of a distributed scheduler. This project starts with a minimal, testable abstraction.

## Example

```java
import io.github.ayda8.asteria.flow.workflow.Workflow;
import io.github.ayda8.asteria.flow.engine.WorkflowEngine;

var workflow = Workflow.builder("text-processing")
    .step("trim", value -> ((String) value).trim())
    .step("upper", value -> ((String) value).toUpperCase())
    .build();

var result = new WorkflowEngine().execute(workflow, " hello ");
System.out.println(result.output()); // HELLO
```

Each task receives the previous task's result. On failure, processing stops and the result includes the failed step, exception and completed steps. There is no rollback of completed side effects.

## Development

Requires JDK 21 and Maven.

```bash
mvn verify
```

## Design principles

- No Spring dependency in the core.
- Sequential execution with immutable workflow definitions.
- Explicit failure outcomes.
- Small scope and tests before features.

Read the [architecture](docs/architecture.md), [roadmap](docs/roadmap.md), and [decision record](docs/adr/0001-sequential-first.md).

Licensed under [Apache 2.0](LICENSE). See [CONTRIBUTING.md](CONTRIBUTING.md).
