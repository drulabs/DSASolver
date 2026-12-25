# Practice workflow

Follow [instructions.md](instructions.md) for AI boundaries and repository conventions.

Use [vscode-setup.md](vscode-setup.md) for the recommended editor settings and the shared `current_internal.jar` workflow.

1. Select a problem and its destination: a dated `practice/<year>/<month-folder>/` folder (for example, `practice/2027/Jan/`; follow the naming used within that year) or an appropriate topic folder.
2. Prepare a clear statement, Kotlin signature, neutral fixtures, and test harness. AI may generate this structure and the test cases.
3. Leave a TODO comment and `TODO("Implement independently")` inside the solution function. Keep solution-related helper functions unimplemented too.
4. The learner implements the solution manually with AI assistance and all forms of code autocompletion disabled for that work.
5. Run the exercise independently. An unimplemented scaffold is expected to report unimplemented cases; a completed attempt should be checked against the full test set.
6. The learner investigates failures, changes the implementation, and reasons about correctness and complexity independently. AI may add requested tests or correct an independently verified test expectation, while preserving learner code.

Before saving a new scaffold, check that the statement and signature agree, expected results are trustworthy, valid alternative outputs are accepted, and no solution logic or hints have slipped into comments or test helpers.

Preserve existing attempts and unrelated local changes. Do not bulk-format, rename, or reorganize historical exercises as part of adding a scaffold or tests.
