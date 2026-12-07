# RQ1 AUROC evidence

`auroc_three_file.zip` is the four-project, five-method Java AUROC package.
It contains the frozen experiment design, three-file generated repositories,
detector observations, per-sample scores, and analysis outputs. Inspect the
archive with `unzip -l auroc_three_file.zip`; its member paths begin with
`auroc_three_file/`.

The design has 20 paired seeds (`100`–`119`) per project and method and five
generation strengths (`0`, `0.5`, `1`, `2`, `3`), totaling 2,000 states.
All 400 strength-0 states and 1,578 positive-strength states completed and
have finite scores for `Main.java` and `MainTest.java`. The other 22
positive-strength generations did not finish and are recorded as missing
scores. The AUROC calculation does not condition on Docker Pass.

The principal result is repository-mean AUROC and FNR at 5% empirical FPR.
For each project and positive strength, the 20 positive scores are compared
with that project's 20 strength-0 controls. The threshold is selected from
those controls so no more than one of 20 is called positive. The four
strengths are averaged within each project, then the four projects are
averaged equally. The package includes `method_summary.csv`,
`project_intensity_metrics.csv`, and `cohort_scores.csv`, plus per-file
analyses, score distributions, coverage and uncertainty records.

EWD uses detector-intensity-dependent entropy weighting. Its strength-0
controls are scored under each corresponding positive detector intensity
before comparison. Other methods use their recorded strength-0 scores.
Confidence intervals use 10,000 project-and-seed bootstrap draws (seed
20261206). The
incomplete positive generations are excluded from score-based metrics and
accounted for in coverage and sensitivity outputs.

From the artifact root, verify every archive member hash, source/detector
record, and recomputed result with:

```bash
python3 results/RQ1/08_detectability/verify_auroc_three_file.py --verify
```

These AUROC estimates describe four selected Java projects and the listed
strengths. The 14-project Java strength sweep under
`../09_small_java_strength_sweep/` has a separate cohort for applicability
and RDSC.
