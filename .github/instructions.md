# Repository instructions

This is a personal data structures and algorithms practice repository written in Kotlin. The learner implements every solution independently, without AI assistance or any form of code autocompletion. AI is used only to generate exercise structure and test cases.

## AI boundaries

- Create problem statements, function signatures, neutral input/output models, test fixtures, and test runners when requested.
- Leave the exercise's solution function (usually `solve`, sometimes a problem-specific name or a method on `Solution`) unimplemented.
- Put an explicit TODO comment inside that function and use Kotlin's `TODO()` as the placeholder. Do not return a plausible default value that could accidentally pass tests.
- Do not generate algorithms, pseudocode, solution helpers, implementation hints, completed solutions, optimizations, or code completions for the learner's solution.
- Preserve existing learner code, including incomplete attempts. Do not replace it with a TODO, debug it, refactor it, or repair it automatically.
- When tests fail, report the input, expected result, and actual result or exception. Leave diagnosis and implementation changes to the learner.
- Keep fixture builders and output validators limited to test infrastructure. Do not hide a reference solution in a helper or generate expected results by calling the function under test.

## Repository conventions

- Use standalone `.kt` files with a problem statement, a solution signature, and a runnable `main()` test harness. Match nearby files rather than introducing a framework or build system.
- Put dated practice in `practice/<year>/<month-folder>/`. Existing 2026 folders retain names such as `practice/2026/nov2026/`; 2027 uses month names such as `practice/2027/Jan/` and `practice/2027/Feb/`. Follow the month-folder naming used within the target year. Use the requested date or current practice period; do not infer it from the latest existing folder.
- Topic folders include `bst/`, `heap/`, `linkedlist/`, `prefixSum/`, and `tree/`. Root-level files are older standalone exercises. Avoid reorganizing existing work.
- Use descriptive Kotlin filenames and preserve existing function names and signatures when adding tests.
- Include the problem title, source identifier when known, clear input/output behavior, examples, constraints, and mutation requirements. Do not invent missing constraints or add algorithm hints.
- Add only neutral data models and construction/printing helpers needed for inputs such as trees and linked lists. Any behavior that is itself the exercise remains a TODO.

## Interview prep recalls

[recalls.md](recalls.md) is the learner-maintained list of tricky or difficult problems that must be revisited for interview preparation. Preserve its entries and update it when requested. Each row records a serial number, title, location relative to the repository root (`NA` when unavailable), and an optional LeetCode link or problem number.

## New exercise shape

```kotlin
/*
 * Problem: <title and source identifier, if known>
 * <Statement, examples, constraints, and input mutation contract.>
 */

fun solve(nums: IntArray): Int {
    // TODO: Implement independently, without AI or code autocompletion.
    TODO("Implement independently")
}

fun main() {
    // Add concrete inputs, independently checked expected results,
    // and a runner that prints PASS/FAIL with useful diagnostics.
}
```

Adapt parameter and return types to the exercise. `main()` runs tests; the TODO belongs in the solution function, not in the test runner.

## Test requirements

- Cover standard examples, smallest valid inputs, relevant boundaries, duplicates, and representative varied cases. Include empty inputs, negatives, or invalid inputs only when the problem contract allows them.
- Check expected results independently. Never change an expectation just to match the learner's output.
- Use `contentEquals` for primitive arrays and appropriate structural comparisons for nested arrays, trees, and linked lists.
- When several answers are valid, validate the output's required properties and any optimality requirement instead of requiring one exact arrangement. Keep validators free of solution logic.
- Copy mutable fixtures before invocation when needed. Check input preservation only if the contract requires it; allow mutation for in-place exercises.
- Show test name or number, input, expected result or properties, actual result, and PASS/FAIL. Handle `NotImplementedError` as an explicit unimplemented result so remaining cases can run.
- Distinguish an unimplemented exercise from a completed solution that passed tests. Never claim an exercise is solved because its scaffold compiles.

## Running exercises

Files commonly reuse top-level names such as `solve`, `main`, `Node`, and `TreeNode`. Compile one exercise at a time, with any dependencies it actually needs. Do not compile the entire repository as one Kotlin module.

With `kotlinc` and Java available, an example is:

```sh
kotlinc practice/2026/nov2026/NextGreaterElement.kt -include-runtime -d current_internal.jar && java -jar current_internal.jar
```

Reuse the single root-level `current_internal.jar` for every exercise; do not create per-exercise JAR files. Run one exercise at a time because the output is shared. Keep compiled artifacts out of version control. The existing `.gitignore` excludes `out/`, `*.jar`, `current_internal.jar`, `.idea/`, and `.DS_Store`.

See [vscode-setup.md](vscode-setup.md) for recommended completion settings, the Code Runner command, and hiding the shared JAR in Explorer.

See [goals.md](goals.md) for learning goals and [practice-workflow.md](practice-workflow.md) for the exercise workflow.
