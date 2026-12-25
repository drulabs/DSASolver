# VS Code setup for independent practice

Open `DSASolver` as the workspace folder. Install Kotlin's command-line compiler and a JDK, and ensure `kotlinc` and `java` are available in VS Code's terminal. The existing workflow uses the Code Runner extension to compile and run the active Kotlin file.

## Recommended workspace settings

Merge the following into `.vscode/settings.json` using **Preferences: Open Workspace Settings (JSON)**. These settings apply to this repository. This document is a recommendation; it does not change your editor settings automatically.

```json
{
    "editor.quickSuggestions": {
        "other": "off",
        "comments": "off",
        "strings": "off"
    },
    "editor.suggestOnTriggerCharacters": false,
    "editor.wordBasedSuggestions": "off",
    "editor.inlineSuggest.enabled": false,
    "editor.snippetSuggestions": "none",
    "editor.tabCompletion": "off",
    "editor.acceptSuggestionOnEnter": "off",
    "editor.parameterHints.enabled": false,
    "editor.inlayHints.enabled": "off",
    "code-runner.ignoreSelection": true,
    "code-runner.saveFileBeforeRun": true,
    "code-runner.executorMap": {
        "kotlin": "cd \"$workspaceRoot\" && kotlinc \"$fullFileName\" -include-runtime -d current_internal.jar && java -jar current_internal.jar"
    },
    "files.exclude": {
        "**/current_internal.jar": true
    }
}
```

The runner command is for the existing macOS/zsh setup. Quoted paths support spaces in filenames and workspace paths. `ignoreSelection` ensures that running a file compiles the whole exercise even when text is selected.

Disable completion and AI coding extensions for this workspace using the extension's **Disable (Workspace)** action. Do not manually invoke completion commands while implementing solutions. Editor suggestion settings alone do not disable every extension's commands or AI features. AI may still be used separately to request scaffolding and tests under [instructions.md](instructions.md).

## One reusable JAR

Every exercise run writes to the same `current_internal.jar` in the repository root. Each successful compilation overwrites it, so running different exercises does not accumulate per-exercise JAR files. The `&&` operators ensure Java runs only after compilation succeeds.

Both `*.jar` and `current_internal.jar` are already in `.gitignore`. The `files.exclude` setting additionally hides the shared JAR from VS Code's Explorer. Git ignoring controls version tracking; Explorer hiding controls visual clutter.

Run one exercise at a time because all runs share this output file. Compile only the active exercise and any dependencies it actually needs; many files reuse names such as `solve`, `main`, and `Node`.

For the same workflow from a terminal at the repository root:

```sh
kotlinc practice/2026/nov2026/NextGreaterElement.kt -include-runtime -d current_internal.jar && java -jar current_internal.jar
```

## Daily workflow

1. Open an exercise's `.kt` file and save it.
2. Implement the TODO independently with completion disabled.
3. Use Code Runner's **Run Code** command to execute its `main()` test harness.
4. Read the test results and investigate failures yourself.

The solution function, usually `solve`, is reserved for the learner. `main()` contains the generated test runner. See [practice-workflow.md](practice-workflow.md) for the full practice workflow.
