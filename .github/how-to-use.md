# How to use this repository

This is a personal data structures and algorithms practice repository written in Kotlin. You can use it to explore exercises, practise independently, and revisit problems over time. Existing implementations are the owner's practice attempts; their presence does not guarantee correctness or completion.

## Find an exercise

The repository has two main ways to browse problems:

- Topic folders: `bst/`, `tree/`, `heap/`, `linkedlist/`, and `prefixSum/`.
- Dated practice folders: `practice/<year>/<month-folder>/`. For example, `practice/2026/nov2026/` contains earlier practice, while `practice/2027/Jan/` and `practice/2027/Feb/` use the newer month naming.

Root-level Kotlin files are older standalone exercises. A problem may appear in more than one folder because it has been revisited.

Most exercise files contain a problem statement, a solution function or class, and a `main()` function with test inputs. Some older files print results for manual inspection; others report PASS/FAIL against expected results.

## Set up your environment

1. Clone or download the repository and open its root folder in your editor.
2. Install a JDK and the Kotlin command-line compiler.
3. Confirm that both commands are available in your terminal:

```sh
java -version
kotlinc -version
```

For the recommended VS Code settings and Code Runner configuration, see [VS Code setup](vscode-setup.md). Those settings are documented recommendations and must be applied manually.

## Run one exercise

From the repository root, compile the exercise you want to run, then execute its test harness:

```sh
kotlinc practice/2026/nov2026/NextGreaterElement.kt -include-runtime -d current_internal.jar && java -jar current_internal.jar
```

Replace the Kotlin file path with your chosen exercise. The command runs Java only if compilation succeeds.

Compile one exercise at a time, including any dependencies it actually needs. Many exercises reuse names such as `solve`, `main`, `Node`, and `TreeNode`, so compiling the whole repository together can cause naming conflicts.

Use the same root-level `current_internal.jar` for every run. Each successful compilation overwrites it, and Git ignores JAR files. Run exercises sequentially because they share this output file.

## Practise a problem

1. Read the statement, examples, constraints, and input mutation requirements.
2. For a fresh attempt, work in your own copy or a new exercise file while preserving existing attempts. Follow the nearby standalone-file format.
3. Implement the solution independently with AI assistance and code autocompletion disabled.
4. Run the file's `main()` test harness and compare the actual results with the expected results or required properties.
5. Investigate failures and make implementation changes yourself. Check correctness and time and space complexity before considering the exercise complete.

A `TODO()` solution is an unimplemented exercise. Passing the supplied examples alone does not establish correctness or mastery.

## Use AI within the practice rules

AI may prepare a clear problem statement, Kotlin signature, neutral fixtures, and reliable tests. New solution functions and solution-related helpers must retain an explicit TODO comment and Kotlin `TODO()` until the learner implements them.

AI must preserve existing attempts. It must not implement, complete, debug, refactor, or optimize your solution, or supply algorithms, pseudocode, or solution hints. When a test fails, AI may report the input, expected result, and actual result or exception; you investigate the cause.

Read [Repository instructions](instructions.md) for the complete rules, [Practice workflow](practice-workflow.md) for the exercise process, and [Practice goals](goals.md) for what this repository aims to build.
