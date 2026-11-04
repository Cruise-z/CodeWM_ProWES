# RQ1 point evaluation logs

This folder contains the `evaluation.log` for every point with an execution log listed in `data/watermark_points.csv`, saved byte for byte as `evaluation.txt`. Its directory path identifies the project, language, method configuration, strength, and evaluation run. `manifest.csv` maps every text file to its source log, point labels, byte count, and SHA-256 hash. `log_category` is the direct outcome from the execution log; `category` is the analysis label, which can be `Excluded` for a logged point that is omitted from the analysis aggregates.

The folder contains execution logs, not watermark detector score files. Unexecuted strengths have no evaluation log and are absent here.
