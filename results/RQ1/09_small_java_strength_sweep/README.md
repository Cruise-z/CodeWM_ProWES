# RQ1 small Java strength sweep

This dataset contains 14 Java projects and 20 watermark configurations per
project. Each configuration has one qualified strength-0.0 repository and a
fixed positive-strength grid of 0.1 through 15.0. The per-strength evidence
tree contains the complete generated repositories whose Java source changed
from the preceding complete generation in the same batch.

`final_architectures/` contains the 14 selected architecture checkpoints,
their qualified Java baselines, seeds, and Docker Pass evidence. Run
`python3 results/RQ1/09_small_java_strength_sweep/final_architectures/verify.py`
from the artifact root to verify its file and repository hashes.

The path identifies the project, language, watermark method, configuration,
RNG seed, and strength:

```text
per_strength_evidence/<project>/<project>_java/results/
  <task>_<method>_T=<temperature>_rngS=<seed>_<parameters>/
    batch_config.json
    batch_manifest.json
    <task>_0.0/<task>/pom.xml
    <task>_0.0/<task>/src/main/java/Main.java
    <task>_0.0/<task>/src/test/java/MainTest.java
    <task>_<strength>/
      <task>/pom.xml
      <task>/src/main/java/Main.java
      <task>/src/test/java/MainTest.java
      <task>/*_wm_detRes.txt
      generation_evidence.json
      score_record.json
      phase_status.json
      stage_logs/*.log
      evaluation.log
      classification.json
      manifest.json
```

`batch_manifest.json` indexes the baseline and every retained positive-strength
point. Each point manifest records the source hash and SHA-256 for its published
files. `generation_evidence.json` records complete three-file generation, served
model hashes, and per-file hashes before and after the source normalization
step. The phase status and stage logs record the Java validation commands and
their exit codes. The final outcome is derived from the staged Maven protocol:
protocol validation, compilation/configuration/dependency resolution,
`mvn test`, packaging, then `mvn exec:java`. The labels are `Pass`, `BE` (build,
configuration, dependency, or packaging failure), `TE` (required test phase
failed, including a test-command timeout), `RE` (post-test runtime check
failed), and `unclassified`
when the available evidence cannot establish one of those outcomes. The
specific terminal stage and reason remain in `classification.json`.

The score record contains the detector's per-file values or a recorded detector
error. A changed source snapshot and a Docker outcome do not by themselves
establish detector success. CodeIP random-mode sidecars provide per-file
`bit_accuracy` and `exact_match` for message recovery; they do not provide a
continuous `z_score` and are excluded from continuous-score analyses. The
published record leaves recovery fields empty when the detector reports an
error. Other methods also retain incomplete score records where the raw
detector supplied no numeric value.

From the artifact root, rebuild the point and batch summaries and verify
published file hashes:

```bash
python3 results/RQ1/09_small_java_strength_sweep/scripts/recompute.py --verify
```
