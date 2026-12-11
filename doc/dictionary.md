# StarDict dictionary support

FunDa uses a native Kotlin StarDict reader inspired by SDCV query behavior. It does not bundle or execute the SDCV command-line program.

## Install one dictionary

1. Open **Reader Tools** and choose **Import Dictionary** (or **Replace Dictionary**).
2. Select the individual dictionary folder containing one matching set of `.ifo`, `.idx` (or `.idx.gz`), and `.dict` (or `.dict.dz`) files.
3. FunDa imports that dictionary into app-private storage. Selecting another folder replaces the active dictionary.
4. Select/copy text with the reader selection gesture, or open **Dictionary Lookup** from Reader Tools to enter a word.

For dictionaries in KOReader's `koreader/data/dict/` folder, select the individual dictionary subfolder, not the parent `dict` folder.

## Lookup behavior

Long-press lookup tries:

1. Exact headword match (case-insensitive).
2. `.syn` synonym lookup, when the dictionary includes a `.syn` file.
3. Fuzzy headword suggestions using bounded edit distance when no exact or synonym match exists.

The user can tap a fuzzy suggestion to look it up. The manager also exposes separate APIs for wildcard headword searches (`*` and `?`) and full-text definition searches. Those search APIs are not yet exposed as a standalone search screen.

## Supported files

- `.ifo` metadata (`bookname` is used for the installed dictionary label).
- `.idx` and gzip-compressed `.idx.gz` indexes.
- `.dict` and gzip/dictzip `.dict.dz` data files (decompressed into app-private storage for random access).
- Optional `.syn` synonym index.

## Storage and privacy

The Android Storage Access Framework folder picker is used. FunDa copies the selected dictionary files into its private app storage for reliable random-access lookup. The original KOReader files are not modified. Only one dictionary is active at a time, and no broad shared-storage permission is requested.

## Current limitations

- Morphological stemming (for example, `running` to `run`) is not implemented.
- Dictionary definitions are rendered in an isolated WebView with JavaScript and file/content access disabled.
- Wildcard and full-text APIs exist but do not yet have a dedicated search UI.
- Fuzzy matching is a simple bounded Levenshtein-distance suggestion pass, not a byte-for-byte reproduction of every SDCV option or ranking rule.
