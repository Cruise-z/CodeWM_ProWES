#!/usr/bin/env python3
"""Verify the compressed three-file Java AUROC evidence and reproduce tables."""

from __future__ import annotations

import argparse
import ast
import csv
import hashlib
import json
import math
from pathlib import Path
import subprocess
import sys
import tempfile
import zipfile


HERE = Path(__file__).resolve().parent
ARCHIVE = HERE / 'auroc_three_file.zip'
PREFIX = 'auroc_three_file/'


def sha(data: bytes) -> str:
    return hashlib.sha256(data).hexdigest()


def rows(path: Path) -> list[dict[str, str]]:
    with path.open(encoding='utf-8', newline='') as stream:
        return list(csv.DictReader(stream))


def check_zip(path: Path, destination: Path) -> tuple[int, dict]:
    with zipfile.ZipFile(path) as archive:
        names = archive.namelist()
        if len(names) != len(set(names)) or any(not name.startswith(PREFIX) for name in names):
            raise ValueError('archive has duplicate or unexpected member names')
        manifest_name = PREFIX + 'MANIFEST.json'
        if manifest_name not in names:
            raise ValueError('archive lacks MANIFEST.json')
        manifest = json.loads(archive.read(manifest_name))
        expected = manifest['members']
        if set(names) != set(expected) | {manifest_name}:
            raise ValueError('archive members differ from MANIFEST.json')
        if len(expected) != manifest['member_count']:
            raise ValueError('manifest member count differs')
        for info in archive.infolist():
            relative = info.filename[len(PREFIX):]
            parts = Path(relative).parts
            if (not relative or relative.startswith('/') or '..' in parts
                    or '.git' in parts
                    or info.is_dir() or (info.external_attr >> 16) & 0o170000 == 0o120000):
                raise ValueError(f'unsafe archive member: {info.filename}')
            payload = archive.read(info)
            if info.filename != manifest_name:
                evidence = expected[info.filename]
                if len(payload) != evidence['bytes'] or sha(payload) != evidence['sha256']:
                    raise ValueError(f'archive member SHA mismatch: {info.filename}')
            target = destination / relative
            target.parent.mkdir(parents=True, exist_ok=True)
            target.write_bytes(payload)
    return len(names), manifest


def validate_evidence(root: Path, manifest: dict) -> tuple[int, int]:
    data = root / 'data'
    plan = json.loads((data / 'plan.json').read_text())
    status = rows(data / 'generation_status.csv')
    files = rows(data / 'file_scores.csv')
    if len(plan['states']) != len(status) or len(status) != 2000:
        raise ValueError('plan/status coverage differs from 2,000 states')
    complete = {r['planned_state_id']: r for r in status if r['status'] == 'complete'}
    if len(complete) != 1978 or len(files) != 3956:
        raise ValueError('scored state/file coverage differs')
    if sum(r['status'] == 'generation_incomplete' for r in status) != 22:
        raise ValueError('incomplete-state coverage differs')
    if {s['state_id'] for s in plan['states']} != {r['planned_state_id'] for r in status}:
        raise ValueError('plan/status state identities differ')
    if {r['planned_state_id'] for r in files} != set(complete):
        raise ValueError('file score states differ from completed states')
    by_state: dict[str, list[dict[str, str]]] = {}
    for row in files:
        by_state.setdefault(row['planned_state_id'], []).append(row)
    for state_id, record in complete.items():
        if len(by_state.get(state_id, [])) != 2:
            raise ValueError(f'incomplete source-file scores: {state_id}')
        base = data / record['run_dir']
        generation = json.loads((base / 'generation_record.json').read_text())
        score = json.loads((base / 'score_record.json').read_text())
        if (generation['planned_state_id'] != state_id
                or generation['status'] != 'complete'
                or generation['generation_complete'] is not True
                or score['run_id'] != record['run_id']):
            raise ValueError(f'raw state record mismatch: {state_id}')
        for item in generation['source_manifest']:
            target = base / 'source' / item['path']
            payload = target.read_bytes()
            if len(payload) != item['bytes'] or sha(payload) != item['sha256']:
                raise ValueError(f'source manifest mismatch: {state_id}/{item["path"]}')
        if not (base / 'source/pom.xml').is_file():
            raise ValueError(f'missing pom.xml: {state_id}')
        for row in by_state[state_id]:
            relative = row['relative_path']
            if relative not in ('src/main/java/Main.java', 'src/test/java/MainTest.java'):
                raise ValueError(f'unexpected scored file: {state_id}/{relative}')
            if sha((base / 'source' / relative).read_bytes()) != row['source_sha256']:
                raise ValueError(f'source score hash mismatch: {state_id}/{relative}')
            sidecar_name = ('Main_wm_detRes.txt' if relative.endswith('/Main.java')
                            else 'MainTest_wm_detRes.txt')
            raw = (base / 'detector' / sidecar_name).read_bytes()
            if sha(raw) != row['detres_sha256']:
                raise ValueError(f'detector sidecar hash mismatch: {state_id}/{relative}')
            detector = ast.literal_eval(raw.decode('utf-8'))
            field = row['score_field']
            strategy = row['strategy_key']
            values = detector[strategy] if strategy else next(iter(detector.values()))
            if float(values[field]) != float(row['raw_score']):
                raise ValueError(f'detector value mismatch: {state_id}/{relative}')
    for record in status:
        state_id = record['planned_state_id']
        base = data / record['run_dir']
        generation = json.loads((base / 'generation_record.json').read_text())
        if generation['planned_state_id'] != state_id:
            raise ValueError(f'generation record state mismatch: {state_id}')
        for trace in generation['token_traces']:
            name = Path(trace['path']).name
            if sha((base / 'token_traces' / name).read_bytes()) != trace['sha256']:
                raise ValueError(f'token trace SHA mismatch: {state_id}/{name}')

    for project, arch in plan['architectures'].items():
        arch_root = root / arch['unit_dir']
        for key, filename in (('team_sha256', 'team.json'),
                              ('architecture_prompt_sha256', 'prompt.txt'),
                              ('architecture_model_config_sha256', 'model_config.json'),
                              ('architecture_evidence_sha256', 'evidence.json')):
            if sha((arch_root / filename).read_bytes()) != arch[key]:
                raise ValueError(f'architecture input hash mismatch: {project}/{filename}')
        if not (root / arch['input_repo']).is_dir():
            raise ValueError(f'architecture input repository missing: {project}')

    ewd_input_path = root / 'derived_fixed_ewd/input_manifest.json'
    ewd_input = json.loads(ewd_input_path.read_text())
    if (ewd_input['source_plan_sha256'] != sha((data / 'plan.json').read_bytes())
            or ewd_input['scorer_sha256'] != sha((root / 'ewd_matched_rescore.py').read_bytes())
            or ewd_input['external_model_id'] != plan['model']['id']
            or ewd_input['model_path'] is not None
            or len(ewd_input['tasks']) != 160):
        raise ValueError('EWD rescore input contract differs')
    seen_tasks: set[tuple[str, str]] = set()
    for task in ewd_input['tasks']:
        state_id = task['state_id']
        role = task['file_role']
        task_key = (state_id, role)
        if task_key in seen_tasks or role not in ('main_file', 'test_file'):
            raise ValueError(f'duplicate EWD task: {task_key}')
        seen_tasks.add(task_key)
        record = complete.get(state_id)
        if record is None or record['method'] != 'ewd' or float(record['strength']) != 0:
            raise ValueError(f'EWD task is not a scored strength-zero state: {task_key}')
        base = data / record['run_dir']
        expected_trace_root = (base / 'token_traces').resolve()
        trace_path = (root / task['trace_path']).resolve()
        if trace_path.parent != expected_trace_root or sha(trace_path.read_bytes()) != task['trace_sha256']:
            raise ValueError(f'EWD trace input mismatch: {task_key}')
        if (sha((base / 'generation_record.json').read_bytes()) != task['generation_record_sha256']
                or sha((base / 'score_record.json').read_bytes()) != task['score_record_sha256']
                or sha((base / 'source' / task['relative_path']).read_bytes()) != task['source_sha256']):
            raise ValueError(f'EWD source/record input mismatch: {task_key}')
    if len(seen_tasks) != 160:
        raise ValueError('EWD task identity coverage differs')

    matched = rows(root / 'derived_fixed_ewd/matched_negative_file_scores.csv')
    if len(matched) != 640:
        raise ValueError('EWD matched file score coverage differs')
    seen_matched: set[tuple[str, str, str]] = set()
    for record in matched:
        state_id = record['control_state_id']
        role = record['aggregation']
        strength = record['strength']
        key = (state_id, role, strength)
        if key in seen_matched:
            raise ValueError(f'duplicate EWD matched file score: {key}')
        seen_matched.add(key)
        source = json.loads((root / 'derived_fixed_ewd/negative_files'
                             / state_id / f'{role}.json').read_text())
        if (source['control_state_id'] != state_id
                or source['trace_sha256'] != record['source_trace_sha256']
                or source['source_sha256'] != record['source_sha256']
                or float(source['scores'][strength]) != float(record['score'])):
            raise ValueError(f'EWD file rescore record mismatch: {key}')
    if len({k[0] for k in seen_matched}) != 80:
        raise ValueError('EWD matched controls require 80 zero-strength states')
    export = json.loads((root / 'derived_fixed_ewd/export_metadata.json').read_text())
    if export['negative_file_scored'] != 640 or export['negative_aggregate_scored'] != 1280:
        raise ValueError('EWD export metadata coverage differs')
    if export['input_manifest_sha256'] != sha(ewd_input_path.read_bytes()):
        raise ValueError('EWD input manifest hash differs')
    if sha((root / 'derived_fixed_ewd/matched_negative_file_scores.csv').read_bytes()) != export['matched_negative_file_scores_sha256']:
        raise ValueError('EWD file export hash differs')
    if sha((root / 'derived_fixed_ewd/matched_negative_scores.csv').read_bytes()) != export['matched_negative_scores_sha256']:
        raise ValueError('EWD repository export hash differs')
    if manifest['counts']['planned_states'] != 2000 or manifest['counts']['scored_states'] != 1978:
        raise ValueError('manifest coverage differs')
    return len(status), len(complete)


def recompute(root: Path, output: Path) -> tuple[int, int]:
    result = subprocess.run(
        [sys.executable, str(root / 'analyze_matched.py'),
         '--input-root', 'data',
         '--ewd-controls', 'derived_fixed_ewd/matched_negative_scores.csv',
         '--output-root', str(output), '--bootstrap', '10000'],
        cwd=root, check=True, capture_output=True, text=True)
    expected = root / 'derived_matched_intensity'
    csv_files = sorted(expected.glob('*.csv'))
    if len(csv_files) < 7:
        raise ValueError('missing final AUROC result CSVs')
    for published in csv_files:
        calculated = output / published.name
        if not calculated.is_file() or calculated.read_bytes() != published.read_bytes():
            raise ValueError(f'recomputed AUROC CSV differs: {published.name}')
    published_metadata = expected / 'analysis_metadata.json'
    if ((not published_metadata.is_file())
            or (output / 'analysis_metadata.json').read_bytes() != published_metadata.read_bytes()):
        raise ValueError('recomputed AUROC analysis metadata differs')
    method_rows = rows(output / 'method_summary.csv')
    project_intensity_rows = rows(output / 'project_intensity_metrics.csv')
    primary = [r for r in method_rows if r['aggregation'] == 'repository_mean']
    if len(primary) != 5 or len(project_intensity_rows) != 320:
        raise ValueError('final AUROC table coverage differs')
    for record in primary:
        for field in ('auroc', 'auroc_ci_low', 'auroc_ci_high', 'fnr5'):
            if not math.isfinite(float(record[field])):
                raise ValueError(f'non-finite final method result: {record["method"]}/{field}')
    return len(method_rows), len(project_intensity_rows)


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--verify', action='store_true', help='verify archive and recompute tables')
    parser.add_argument('--archive', type=Path, default=ARCHIVE)
    args = parser.parse_args()
    if not args.verify:
        parser.error('pass --verify')
    with tempfile.TemporaryDirectory(prefix='prowes-auroc-') as temporary:
        folder = Path(temporary)
        root = folder / 'auroc_three_file'
        member_count, manifest = check_zip(args.archive, root)
        planned, scored = validate_evidence(root, manifest)
        method_rows, project_intensity_rows = recompute(root, folder / 'recomputed')
    print(json.dumps({'status': 'ok', 'member_count': member_count,
                      'planned_states': planned, 'scored_states': scored,
                      'method_rows': method_rows,
                      'project_intensity_rows': project_intensity_rows,
                      'archive_sha256': sha(args.archive.read_bytes())},
                     sort_keys=True))


if __name__ == '__main__':
    main()
