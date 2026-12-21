# ADR 0001 — Sequential execution first

**Status:** Accepted for prototype.

## Context
Asteria Flow needs well-defined execution and failure semantics before concurrency.

## Decision
Run steps synchronously, in order, in the calling thread. Pass each step's output to the next. On the first thrown `Exception`, stop execution and return a failed result with the failed step name and last completed value.

## Consequences
Simple and predictable behavior; long-running steps block the caller. Side effects are not rolled back. No cancellation, timeout, retry, or persistence.
