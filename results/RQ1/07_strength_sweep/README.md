# Project-Level Watermark Applicability Evidence

This package contains point-level applicability observations, their Docker
evaluation logs, generated repository snapshots, batch summaries, and scripts
for validation and analysis.
The five evaluated tasks are all games: `brick_breaker`, `caro`,
`flappy_bird`, `snake`, and `tank_battle`. Results across C++, Java, and Python
should be interpreted within this exploratory, game-domain sample.

## Package contents

```text
data/watermark_points.csv          Point table used for analysis
data/<project>/<language>/         Log-derived per-configuration batch summaries
per_strength_evidence/            Batch ZIP archives with generated repositories and Docker logs
per_strength_evidence/manifest.csv        Point-to-log paths, provenance, sizes, hashes
per_strength_evidence/repository_manifest.csv
                                   Point-to-repository-file paths and hashes
per_strength_evidence/baseline_strength_index.csv
                                   One strength-0.0 repository per configuration
per_strength_evidence/baseline_repository_manifest.csv
                                   Source members and hashes for baseline files
per_strength_evidence/snapshot_archive_index.csv
                                   Batch ZIP paths, hashes, member counts, and byte counts
per_strength_evidence/snapshot_archives/
                                   One repository-and-log ZIP per configuration
audit/                         Direct-log input, classifier evidence,
                               fixed-grid summaries and Caro source-state ledger
scripts/build_log_based_master.py  Validate and copy the released direct-log point table
scripts/rebuild_batch_summaries.py Rebuild 302 summaries from the master
scripts/audit_paper_outcomes.py    Inspect paper-defined terminal-stage evidence
scripts/ai_log_assist.py            Optional GPT-4o review of one Docker log
scripts/validate_dataset.py        Table integrity and schema checks
scripts/compute_statistics.py      Derived applicability tables
scripts/plot_results.py            Eighteen method-by-language figures
scripts/extract_docker_logs.py  Rebuild or verify the Docker-log inventory
scripts/import_repository_snapshots.py
                                   Import or verify paired repository snapshots
scripts/import_baseline_snapshots.py
                                   Import or verify strength-0.0 snapshots
scripts/snapshot_archives.py       Pack and verify per-configuration repository-and-log ZIPs
metadata.json                      Counts, schema, and provenance
SHA256SUMS                         File-integrity checksums
```

The repository-level `paper_reproduction/reproduce_rq1_medium_bootstrap.py`
exports five-project cluster-bootstrap intervals to
`paper_reproduction/tables/RQ1/applicability/bootstrap_ci.csv` using this
package's point table and derived project summaries.

## Dataset scope and denominator

The table has 9,777 positive-strength Docker evaluations from 302 parameter
runs. Each run has a planned 150-position protocol grid (`δ=0.1,…,15.0`), for
45,300 positions overall. The 9,777 table rows are recorded effective source
responses: their generated repositories completed, their source snapshots
changed under the runner's comparison, and they have a classified Docker log.
The other 35,523 grid positions have no recorded effective response, calculated
as 45,300 minus 9,777. Among actual Docker logs, outcomes are 1,864 `Pass`,
4,993 `BE`, 2,761 `TE`, and 159 `RE`.

Each of the 302 parameter runs also has a generated repository snapshot at
`δ=0.0`. These snapshots are indexed separately and do not enter the
positive-strength grid. For completed generated outputs, the batch runner
compares its language-specific source snapshot with the previous completed
one; equal snapshots skip the Docker test and have no Docker outcome. The
baseline snapshots provide the comparison input for the first positive-strength
transition. The historical runner may copy unchanged completed outputs into
its raw working directory, but the released snapshot archives do not duplicate
them: an unchanged source snapshot supplies no new Docker-evaluated response.

The four relevant strength-position states are:

| State | Docker outcome and released positive-strength snapshot |
| --- | --- |
| Complete generation with changed source | A classified Docker evaluation and repository snapshot are retained. |
| Complete generation with unchanged source | Docker is skipped; no duplicate snapshot is released. |
| Incomplete generation | No complete repository exists for Docker evaluation; no Docker category is assigned. |
| Planned position not executed | Neither a generated repository nor a Docker outcome was observed. |

The 9,777 rows are the recorded effective responses under the release's
inclusion rule, each paired with a classifiable Docker log; they are not a
subset selected by its Pass/BE/TE/RE result. The 35,523-position fixed-grid
complement is an accounting quantity, not an observed count of unchanged
repositories, generation failures, or unsuccessful watermark embeddings.
The Caro/Python source-state ledger distinguishes completed changed and
unchanged outputs for those 20 configurations. An equally complete
per-position state ledger is unavailable for the other 282 configurations,
so their omitted positions cannot be partitioned by reason from this package.
The archived medium-size runner advances to the next configured strength after
an incomplete generation; it does not implement a ten-position adaptive stop.
An unexecuted higher strength may have produced a new effective response.

The 20 Caro/Python configurations each use 150 positive strengths
(`δ=0.1,…,15.0`), giving 3,000 fixed-grid positions. An effective source
response requires a complete generated repository whose language-specific
source hash differs from the preceding complete response. There are 1,331
such responses; they received Docker evaluation (329 `Pass`, 168 `BE`, and
834 `TE`). The remaining 1,669 grid positions have no recorded effective
response under this definition. The 20 strength-0.0 baselines are
separate. Two additional tables and one figure report these fixed-grid counts;
the Docker-tested denominator for Caro/Python is 1,331.

Use `category` for reported statistics and figures. It equals the Docker-log-
supported outcome retained in `log_category` for every point.
A changed generated response does not by itself establish successful or
detectable watermark embedding.

## Outcome definitions

Docker execution logs and their terminal-stage evidence are the basis for the
released four-class runtime outcomes. The archived batch runner invoked GPT-4o
through aiAPI on Docker logs and used the returned labels for its original
batch counts. The released point table was subsequently reconciled to the
four paper-defined Docker-log outcomes, with retained logs and stage evidence
available for point-level review. Historical model responses are not used by
the current table-rebuilding and statistical scripts.

The `classification_source=direct_log` field identifies the underlying
evidence source (the original Docker evaluation log); it does not indicate
whether supplementary AI assistance was used during interpretation.

- `Pass`: the project follows the interface protocol, completes the required
  build and tests, and starts normally in the short post-build check. The
  evaluator's documented timeout-success policy is honored when its final
  success evidence is present.
- `BE` (pre-test failure): compilation, configuration, dependency resolution,
  packaging, or artifact construction fails before required tests execute;
  this includes pytest collection errors and absence of runnable required
  tests. The Caro/Python ledger uses subtype `docker_build_or_configuration`
  for these Docker-tested outcomes.
- `TE` (Test Error): the project starts the required test step but one or more
  required tests fail, or the test process ends without successful completion
  because of timeout or process termination.
- `RE` (Runtime Error): the project passes build and tests but fails during the
  short post-build execution check.
The outcome order in tables and plots is `Pass`, `BE`, `TE`, `RE`.

## Master-table columns

| Column | Meaning |
| --- | --- |
| `watermark_method` | Watermark method identifier. |
| `project` | Project repository identifier. |
| `language` | `cpp`, `java`, or `python`. |
| `seed_group` | Optional numeric grouping directory below `results`; blank when absent. |
| `method_config` | Parameter-run directory name, including `rngS`. |
| `strength` | Watermark strength for this point. |
| `log_category` | Outcome supported by the selected `evaluation.log` and stage-specific evidence. |
| `category` | Outcome used in analysis; equals `log_category`. |
| `classification_source` | `direct_log` identifies the underlying Docker-log evidence source; it does not encode AI assistance. |
| `embedded` | Table marker for a point with `DTResults`; not detector evidence. |
| `evaluation_log` | Original path to the selected Docker log, relative to `project_level`. |

Each method configuration has a ZIP under `snapshot_archives/` containing its
generated repositories and selected Docker logs. Within that ZIP, each log
retains the original strength and `DTResults` hierarchy, changing only
`evaluation.log` to `evaluation.txt`. `manifest.csv` records the logical log
path, byte count, and SHA-256 for all 9,777 files. These are **Docker execution
logs**, not per-sample watermark detector scores. The manifest paths identify
ZIP members rather than additional loose files. `repository_manifest.csv` maps
all 171,036 retained repository files to the 9,777 Docker-evaluated points.
The 302 `δ=0.0` repositories contain 5,240 files, listed in
`baseline_repository_manifest.csv`; `baseline_strength_index.csv` gives each
configuration's baseline directory and repository digest. The baseline file
manifest also records each source ZIP member and file hash.
`snapshot_archive_index.csv` maps the 302 ZIPs to their SHA-256 hashes and
combined member counts. Source members start with `<strength>/<repository>/`;
log members start with `<strength>/DTResults/`. The two manifests preserve the
point-to-source and point-to-log mappings.

## Batch summaries

The 302 packaged batch JSON files aggregate all classified point outcomes under
the paper's stage-based classification rules. Each JSON also has
`strength_grid_size=150` and `strength_grid_counts`, whose
`[NoEffectiveResponse]` entry is 150 minus its recorded Docker-log point
count. The `counts` field contains only actual Docker outcomes. Each JSON
records its source and the SHA-256 digest of the master table used to rebuild
it. Run
`scripts/rebuild_batch_summaries.py` to reproduce their counts from the master.
For the 20 Caro/Python batches, `counts` retains this Docker-log scope and
`strength_grid_counts` summarizes all 150 positive-strength grid positions per
configuration. Its no-effective-response count is calculated as 150 minus the
number of recorded effective responses in that configuration. `be_subtype_counts`
records the Docker build/configuration subtype of actual Docker `BE` outcomes.

## Validate and regenerate outputs

Python 3.10 or later is required for validation and statistics. Plotting also
requires the packages in `requirements.txt`.

The released point-level records do not separately preserve historical
per-call model responses or usage flags. Their case-level effect on the
original batch labels and any standalone AI classification accuracy cannot be
independently reconstructed from this release. No standalone AI accuracy
evaluation is reported. The historical source names the model alias
`Model.gpt4o_240513`; the service-side model snapshot used in every call is
not independently established by the retained records.

The optional `ai_log_assist.py` script provides a separate post-hoc diagnostic
capability and does not modify the frozen classification labels. To review one
point, select its logical `evaluation.txt` path from `manifest.csv`:

```bash
python3 scripts/ai_log_assist.py --log 'per_strength_evidence/.../evaluation.txt'
```

This verifies the log against `manifest.csv`, `data/watermark_points.csv`, and
`audit/classification_audit.csv`, then reports the frozen category and selected
log length without contacting an API. To request GPT-4o advice, add `--call-ai`,
`--aiapi-config /path/to/config_aiAPI.ini`, and
`--output /path/outside/this/package/review.json`. Use a Python environment
with the `aiAPI` package. Only the selected point's bounded Docker-log lines
and audit stage markers are sent. The output is a separate diagnostic record
with exact log-line citations and a consistency flag; it does not change the
frozen category or derived tables. The audit record may not contain a wrapper
exit code, in which case the prompt marks it unknown.

```bash
python3 scripts/validate_dataset.py
sha256sum -c SHA256SUMS
python3 scripts/compute_statistics.py --output /tmp/rq1-applicability-tables
python3 scripts/plot_results.py --format pdf --output /tmp/rq1-applicability-figures
```

From the artifact root, `./paper_reproduction/reproduce_rq1.sh` writes the six
applicability tables and 18 method-by-language figures, plus two
Caro/Python fixed-grid tables, into the
`paper_reproduction/` tree.
Each method-by-language figure shows every recorded Docker-evaluated point up
to that group's highest effective strength. Its vertical spacing follows the
number of recorded points in each one-unit strength interval, with positive
space reserved for sparse intervals; the tables retain the full 150-position
grid.

The `audit/direct_log_points.csv` input is included in this package, so the
master table can be reproduced locally from the released point labels. This
script verifies and copies those labels; it does not infer all 9,777 categories
afresh from raw log text:

```bash
python3 scripts/build_log_based_master.py --output /tmp/watermark_points.csv
cmp /tmp/watermark_points.csv data/watermark_points.csv
```

The master-table rebuild can also request an optional GPT-4o review of one
selected Docker log. Set `LOG` to a logical
`per_strength_evidence/**/evaluation.txt` path listed in `manifest.csv`, then run:

```bash
python3 scripts/build_log_based_master.py --output /tmp/watermark_points.csv \
  --ai-review-log "$LOG" --call-ai \
  --aiapi-config /path/to/config_aiAPI.ini \
  --ai-output /tmp/rq1-medium-ai-review.json
```

The review checks that the selected point agrees with the direct-log input,
point manifest, and classification audit before sending bounded log evidence.
It writes a separate JSON suggestion and flags disagreements with the formal
stage-based outcome. The rebuilt master preserves the input's original labels.
Omitting `--call-ai` verifies the selected point without contacting the API;
the command never requests AI advice for unselected points.

`audit/classification_audit.csv` records the per-log classifier evidence and
log hashes. `audit/caro_python_strength_states.csv` records complete generated
Caro/Python outputs and their source hashes, including 20 baselines. The
`audit/caro_python_attempt_summary.csv` and
`audit/caro_python_strength_band_summary.csv` tables combine the fixed grid
with the 1,331 recorded effective responses. A position without a recorded
effective response has no Docker label.
`scripts/extract_docker_logs.py --refresh-manifest` checks
archived logs against the packaged classification audit.
`scripts/import_repository_snapshots.py verify` checks the repository files,
their hashes, and point coverage. The Caro/Python source hashes for all 1,331
Docker-evaluated strengths are also checked against the state ledger by
`scripts/validate_dataset.py`.
`scripts/import_baseline_snapshots.py verify` checks all 302 baseline
repositories and their 5,240 files using only the artifact. With the source
ZIP available, add `--archive PATH` to compare each file to the source member.
`scripts/audit_paper_outcomes.py --help` describes the read-only log audit.
