# Blood for JetBrains IDEs

Syntax highlighting for `.blood` files in JetBrains IDEs 2025.3 or later with the **TextMate Bundles** plugin enabled. No Blood compiler is required.

1. Download [Blood.zip](https://github.com/shardmods/jetbrains-blood/releases/latest/download/Blood.zip). Keep it zipped.
2. Open **Settings → Plugins → ⚙ → Install Plugin from Disk** and select the ZIP.
3. Restart if prompted and open a `.blood` file.

The plugin registers [Anomaly's Blood TextMate bundle](https://github.com/anomalyco/blood/tree/b9a28ff65e2aa96d4aeee3d4c0ed570508b41994/editors/textmate). It provides syntax highlighting only. For a manual installation, add the extracted `bundle` directory in **Settings → Editor → TextMate Bundles** instead of installing the plugin.

## Build

Run `./build.sh` with JDK 21, curl, sha256sum and zip on PATH. The script downloads the pinned JetBrains compile dependencies, verifies their checksums and writes `build/Blood.zip`.

Community distribution under the [MIT license](LICENSE).
