# RQ1 small Java strength sweep

This dataset contains 14 Java projects and 20 watermark configurations per
project. Each configuration has one qualified strength-0.0 repository and a
fixed positive-strength grid of 0.1 through 15.0. The per-strength evidence
tree contains the complete generated repositories whose Java source changed
from the preceding complete generation in the same batch.

For the reported evaluation, Docker-test eligibility requires a complete
generation with an effective Java source change. A completed generation with
no such change is treated as a skipped point and has no reported Docker
outcome; it is not archived as a positive-strength snapshot. Some
attempts do not finish all three required files; these partial repositories
are also omitted. A batch stops after 10 consecutive adjacent strengths
that either complete without an effective Java source change or do not
complete generation; a complete changed generation resets the count. Later
planned strengths were not generated. Only retained complete, changed points
have point-level source, detector, and Docker evidence; omitted grid positions
are not individually labeled as unchanged or as Docker errors.

This adaptive stop limits the cost of repeated positions without a new,
complete Java source response: incomplete generations can consume the full
per-file generation budget. It does not establish that unexecuted higher
strengths would also lack an effective response. The released point archives
do not include a full status record or stop-decision log for every planned
strength position, so the exact per-batch trigger history cannot be recovered
from this package alone.

`final_architectures/` contains replay inputs for the 14 selected Java
architectures, their qualified baselines, seeds, and saved Docker Pass evidence.
Run
`python3 results/RQ1/09_small_java_strength_sweep/final_architectures/verify.py`
from the artifact root to verify its file and repository hashes.

The archive path identifies the project, language, watermark method,
configuration, and RNG seed. Each ZIP contains one batch; its member paths
identify every retained strength:

```text
per_strength_evidence/
  MANIFEST.json
  ARCHIVES.json
  baseline_scores.csv
  baseline_detector_sidecars.zip
  archives/<project>/<project>_java/results/<batch>.zip

ZIP members (relative to per_strength_evidence/):
  <project>/<project>_java/results/<batch>/
    batch_config.json
    batch_manifest.json
    <task>_0.0/<task>/{pom.xml,src/main/java/Main.java,src/test/java/MainTest.java}
    <task>_<strength>/
      <task>/{pom.xml,src/main/java/Main.java,src/test/java/MainTest.java}
      <task>/*_wm_detRes.txt
      generation_evidence.json
      score_record.json
      phase_status.json
      stage_logs/*.log
      evaluation.log
      classification.json
      manifest.json
```

`ARCHIVES.json` lists the SHA-256, byte size, and member count of each ZIP.
For one batch, run `unzip -l <archive>.zip` to inspect the members or
`unzip <archive>.zip -d <destination>` to restore its original evidence path.
The recomputation command below verifies and extracts the archives into a
temporary directory automatically. It also accepts an already extracted tree
through `--input-root`.

`batch_manifest.json` indexes the baseline and every retained positive-strength
point. Each point manifest records the source hash and SHA-256 for its published
files. `generation_evidence.json` records complete three-file generation, served
model hashes, and per-file hashes before and after the source normalization
step. The phase status and stage logs record the Java validation commands and
their exit codes. The final outcome is derived from the staged Maven protocol:
protocol validation, compilation/configuration/dependency resolution,
`mvn test`, packaging, then `mvn exec:java`. The labels are `Pass`, `BE` (build,
configuration, dependency, packaging, or test-JVM startup failure before a test
case runs), `TE` (required test phase failed, including a test-command timeout),
`RE` (post-test runtime check failed), and `unclassified` when the available
evidence cannot establish one of those outcomes. The
specific terminal stage and reason remain in `classification.json`; all
published positive-strength points have one of the four classified outcomes.

For a separate, optional examination of one extracted Docker result,
`scripts/ai_log_assist.py` can submit bounded, numbered excerpts from its
`evaluation.log` and `stage_logs/*.log` to GPT-4o through the historical
`aiAPI` wheel. It verifies the point manifest, source hashes, phase record,
and published classification before preparing the request. Without
`--call-ai` it only reports the selected excerpt size and makes no API call.
The API mode requires an explicit `--output` outside the artifact package and
writes a standalone JSON suggestion with exact log-line citations and phase
consistency checks. It does not change `classification.json` or the
recomputed tables. The selected log text leaves this machine only when
`--call-ai` is supplied; this mode uses the paid API configuration and a
Python environment with the historical `aiAPI` wheel installed.

The same optional review is connected to the full classification and table
recomputation entrypoint, `scripts/recompute.py`. It requires `--verify`,
`--call-ai`, and exactly one `--ai-point` matching a `point_path` from
`derived/point_outcomes.csv`. The entrypoint verifies the complete evidence
set, checks the selected point's formal stage-based outcome, and writes one
separate AI suggestion. AI advice never changes the accepted outcome or table
values. The suggestion includes hashes of the manifest, prompt, and model
output; `--ai-output` must be outside this artifact package.

```bash
unzip '<batch archive>.zip' -d /tmp/rq1-small-java-inspect
python3 results/RQ1/09_small_java_strength_sweep/scripts/ai_log_assist.py \
  --point '/tmp/rq1-small-java-inspect/<project>/<project>_java/results/<batch>/<task>_<strength>'
python3 results/RQ1/09_small_java_strength_sweep/scripts/ai_log_assist.py \
  --point '/tmp/rq1-small-java-inspect/<project>/<project>_java/results/<batch>/<task>_<strength>' \
  --call-ai --aiapi-config "$HOME/.config/Personal_config/config_aiAPI.ini" \
  --output /tmp/rq1-small-java-ai-suggestion.json

python3 results/RQ1/09_small_java_strength_sweep/scripts/recompute.py \
  --verify --call-ai \
  --ai-point '<point_path copied from derived/point_outcomes.csv>' \
  --aiapi-config "$HOME/.config/Personal_config/config_aiAPI.ini" \
  --ai-output /tmp/rq1-small-java-recompute-review.json
```

The score record contains the detector's per-file values or a recorded detector
error. A changed source snapshot and a Docker outcome do not by themselves
establish detector success. CodeIP random-mode sidecars provide per-file
`bit_accuracy` and `exact_match` for message recovery; they do not provide a
continuous `z_score` and are excluded from continuous-score analyses. The
published record leaves recovery fields empty when the detector reports an
error. Other methods also retain incomplete score records where the raw
detector supplied no numeric value.

For continuous-score RDSC, `baseline_scores.csv` provides the two Java source
file scores for each scored strength-0.0 batch. Its `detres_member` field points
to the original detector output in `baseline_detector_sidecars.zip`. The
recomputation script checks those raw values and their SHA-256 hashes against
the baseline source in the corresponding batch ZIP. It likewise checks each
positive-strength `score_record.json` against its original detector sidecars
and generated Java source. It computes the project score as the mean of the
two Java file scores, then applies `RDSC(δ)=(sδ-s0)/|s0|` only to changed points
with complete finite scores and `|s0|≥10⁻¹²`. A batch value is weighted by δ;
the method summary averages parameter configurations within each project and
then averages the 14 projects equally. The score coverage and excluded points
are recorded in `derived/rdsc_coverage.json` and the per-point CSV. CodeIP's
message-recovery output has no continuous score and is outside RDSC.

`derived/rdsc_denominator_sensitivity.csv` is a post hoc robustness analysis
with separate normalizations. The `original` rows retain the manuscript's `|s0|` denominator;
the `a0_floor` rows divide by `max(a0, τ)`, where `a0` is the mean of the absolute
strength-0.0 file scores and `τ` is the indicated within-method 5th, 10th,
25th, or 50th percentile of `a0`. The separately named `abs_s0_floor_q25`
variant divides by `max(|s0|, τ)` with the same baseline-only 25th-percentile
`τ`; this changes the original denominator only when `|s0| < τ`, whereas
`max(a0, τ)` also replaces `|s0|` when file-level scores cancel. Their 95%
intervals resample the 14 projects as
clusters (10,000 draws, seed 20261202), keeping each project's configurations
and strengths together and recalculating `τ` in every draw. These rows use the
same scored points; they do not
replace `derived/rdsc_by_method.csv` or the manuscript's RDSC definition.
The q25 variant is also available separately as
`derived/rdsc_stable_q25_by_batch.csv`,
`derived/rdsc_stable_q25_by_project_method.csv`, and
`derived/rdsc_stable_q25_by_method.csv`.
The threshold-only variant has parallel `rdsc_abs_s0_floor_q25_by_batch.csv`,
`rdsc_abs_s0_floor_q25_by_project_method.csv`, and
`rdsc_abs_s0_floor_q25_by_method.csv` outputs in the same directory.
`derived/rdsc_abs_s0_floor_sensitivity.csv` additionally reports the strict
`max(|s0|, τ)` estimator with method-specific baseline-only `τ` at the 5th,
10th, 25th, and 50th percentiles of `a0`, including project-cluster intervals
whose threshold is re-estimated within each bootstrap sample.

From the artifact root, rebuild the point and batch summaries and verify
published file hashes:

```bash
python3 results/RQ1/09_small_java_strength_sweep/scripts/recompute.py --verify
python3 results/RQ1/09_small_java_strength_sweep/scripts/recompute_rdsc.py
python3 results/RQ1/09_small_java_strength_sweep/scripts/recompute_rdsc_stability.py
```
