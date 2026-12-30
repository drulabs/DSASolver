# Kotlin DSA Practice

My personal repository for practising data structures and algorithms in Kotlin. It contains standalone exercises, test harnesses, and repeated attempts at problems over time.

The goal is to build independent problem-solving skill. Existing implementations are practice attempts and may be incomplete or incorrect. See [practice goals](.github/goals.md) for the learning goals and what completing an exercise means.

## Getting started

Start with the [how-to-use guide](.github/how-to-use.md) for environment setup, browsing exercises, and running your first file. If you use VS Code, the [editor setup guide](.github/vscode-setup.md) includes recommended settings and the Code Runner configuration.

With a JDK and `kotlinc` available, run an exercise from the repository root:

```sh
kotlinc practice/2026/nov2026/NextGreaterElement.kt -include-runtime -d current_internal.jar && java -jar current_internal.jar
```

Replace the file path with your chosen exercise. Compile one exercise at a time: files often reuse names such as `solve`, `main`, and `Node`. All runs share the ignored root-level `current_internal.jar`, so run them sequentially.

## Repository layout

| Location | Contents |
| --- | --- |
| [practice/](practice/) | Exercises grouped by year, then practice month |
| [bst/](bst/) | Binary search tree exercises |
| [tree/](tree/) | Binary tree exercises |
| [heap/](heap/) | Heap exercises and operations |
| [linkedlist/](linkedlist/) | Linked-list exercises |
| [prefixSum/](prefixSum/) | Prefix-sum exercises |
| Root-level `.kt` files | Older standalone exercises |

Most exercises include a problem statement, a solution function or class, and a runnable `main()` test harness. Some print results for manual inspection; others report PASS/FAIL. Problems may appear more than once as part of revision.

## Practice approach

Read the problem, implement it independently, run the tests, and investigate failures yourself. Preserve earlier attempts when revisiting a problem. The [practice workflow](.github/practice-workflow.md) describes the full process, from preparing an exercise to checking correctness and complexity.

The [interview prep recalls](.github/recalls.md) list records problems I found tricky or difficult and must revisit before interviews.

## AI assistance policy

AI is used only for exercise scaffolding and reliable tests. Solutions are written independently, with AI assistance and code autocompletion disabled. AI must preserve existing attempts and must not provide solution implementations, debugging, algorithms, pseudocode, or hints.

The [repository instructions](.github/instructions.md) define the complete boundaries, file conventions, and test requirements. [Copilot instructions](.github/copilot-instructions.md) provide the corresponding entry point for GitHub Copilot.
