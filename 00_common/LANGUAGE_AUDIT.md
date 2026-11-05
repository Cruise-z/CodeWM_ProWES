# Language check scope

`tools/check_release_language.py` checks first-party documentation, scripts,
configurations, and report builders for CJK text. Run:

```bash
python3 tools/check_release_language.py
```

The check excludes these immutable inputs and evidence:

- raw RQ1/RQ2 observations and execution logs, including the RQ1 baseline
  attempt, accepted, and replay trees;
- Stage-0 prompts, generated architecture documents, generated initial
  repositories, and the Stage-1 rendered prompts/input contexts reconstructed
  byte-faithfully from those documents and accepted-run sources;
- the frozen MetaGPT tree under `RQ1/source/reproduct/framework/metagpt/` and
  its experiment-time patched copy under `RQ1/source/DT/codeGen/MetaGPT/`;
- frozen auxiliary RAG/sweet-watermark snapshots under
  `RQ1/source/DT/codeGen/modelDeploy/RAG/`;
- the frozen detector server under
  `RQ1/08_detectability/historical_runtime/modelDeployer/`. Its adjacent
  launcher, provenance manifest, and instructions are checked.

These files retain their recorded bytes because changes could alter source
identity, prompts, exception strings, parsing, or repository hashes. For
example, the accepted QR-code project includes a Unicode fixture with code
points U+4E16 and U+754C; its bytes are part of the accepted and replayed
repository identity.
