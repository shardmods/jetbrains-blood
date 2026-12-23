# Blood for JetBrains IDEs

Syntax highlighting for `.blood` files in JetBrains IDEs 2025.3 or later with the **TextMate Bundles** plugin enabled. Highlighting works without the compiler.

1. Download [Blood.zip](https://github.com/shardmods/jetbrains-blood/releases/latest/download/Blood.zip). Keep it zipped.
2. Open **Settings → Plugins → ⚙ → Install Plugin from Disk** and select the ZIP.
3. Restart if prompted and open a `.blood` file.

The plugin registers [Anomaly's Blood TextMate bundle](https://github.com/anomalyco/blood/tree/b9a28ff65e2aa96d4aeee3d4c0ed570508b41994/editors/textmate). For a highlighting-only installation, add the extracted `bundle` directory in **Settings → Editor → TextMate Bundles** instead of installing the plugin.

## Native language server

Install [Blood](https://github.com/anomalyco/blood) and make sure `blood --version` works. The editor uses your local `blood lsp` over standard input and output.

Install and enable [LSP4IJ](https://github.com/redhat-developer/lsp4ij) in Settings → Plugins. The Blood plugin registers the server automatically for `.blood` files through LSP4IJ. Tested against the 0.31.0 API.

If Blood is outside the IDE's PATH, set the `BLOOD_EXECUTABLE` environment variable to the full executable path before launching the IDE.

Open the folder containing `workspace.blood`, then open a `.blood` file and try Go to Definition on a function call. Blood 0.0.19 supports hover, definitions, document and workspace symbols, and folding ranges. It does not offer completion or find references.

## Build

Run `./build.sh` with JDK 21, curl, sha256sum, unzip and zip on PATH. The script downloads the pinned JetBrains compile dependencies, verifies their checksums and writes `build/Blood.zip`.

Community distribution under the [MIT license](LICENSE).
