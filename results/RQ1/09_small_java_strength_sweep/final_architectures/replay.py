#!/usr/bin/env python3
"""Replay selected Java architecture, code generation, or baseline evaluation."""

from __future__ import annotations

import argparse
import asyncio
import json
import os
import re
import shutil
import sys
from pathlib import Path

from verify import ROOT, read_json, verify


ARTIFACT = next((parent for parent in ROOT.parents
                 if (parent / "RQ1" / "source" / "reproduct").is_dir()),
                ROOT.parents[-1])
SOURCE = ARTIFACT / "RQ1" / "source"
FRAMEWORK = SOURCE / "reproduct" / "framework"
TOOLS = SOURCE / "reproduct" / "tools"
EVALUATOR = SOURCE / "reproduct" / "evaluator" / "test_podman.sh"
STOP_URL = "http://127.0.0.1:9/v0"
SOURCE_FILES = ("pom.xml", "src/main/java/Main.java", "src/test/java/MainTest.java")


def update_architecture_documents(repository: Path, section: str, prompt: str) -> None:
    files = sorted((repository / "docs" / section).glob("*.json"))
    if len(files) != 1:
        raise RuntimeError(f"expected one {section} document; found {len(files)}")
    path = files[0]
    value = read_json(path)
    if section == "prd":
        value["Original Requirements"] = prompt
    if section == "task":
        api = value.get("Full API spec")
        if not isinstance(api, str) or not api.strip():
            raise RuntimeError("architecture task lacks a model-authored Full API spec")

        def normalize(item):
            if isinstance(item, dict):
                return {key: normalize(part) for key, part in item.items()}
            if isinstance(item, list):
                return [normalize(part) for part in item]
            if not isinstance(item, str):
                return item

            def file_reference(match):
                name = match.group(1)
                directory = "src/test/java" if name == "MainTest.java" else "src/main/java"
                return f"{directory}/{name}"

            return re.sub(r"(?<![/A-Za-z0-9_.-])([A-Z][A-Za-z0-9_]*\.java)(?![A-Za-z0-9_.-])",
                          file_reference, item)

        value = normalize(value)
        value["Full API spec"] = api
    value["Normative Architecture Requirements"] = prompt
    path.write_text(json.dumps(value, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")


def selected(project: str) -> dict:
    index = read_json(ROOT / "INDEX.json")
    matching = [row for row in index["projects"] if row["project"] == project]
    if len(matching) != 1:
        raise ValueError(f"unknown project: {project}")
    return matching[0]


def code_replay(project: str, output: Path, endpoint: str) -> None:
    if output.exists():
        raise FileExistsError(f"output already exists: {output}")
    item = selected(project)
    unit = ROOT / item["architecture_unit"]
    work = output / "working" / project
    shutil.copytree(unit / "initial_repository" / project, work)
    sys.path.insert(0, str(FRAMEWORK))
    sys.path.insert(0, str(TOOLS))
    from agentCodeGen import codeGen

    record = read_json(ROOT / "qualified_baselines" / project / "baseline_evidence.json")
    settings = record["generation_settings"]
    request = {
        "temperature": settings["temperature"],
        "max_tokens": settings["max_tokens"],
        "parallel": settings["parallel"],
        "rng_seed": item["seed"],
        "internal_processor_names": [],
        "external_processor_names": [],
        "external_processor_params": {},
        "watermark_detect": False,
        "rq1_project": project,
        "rq1_method": "off",
        "rq1_seed": item["seed"],
        "rq1_strength": "0",
        "rq1_run_id": f"replay_{project}_{item['seed']}",
    }
    report = asyncio.run(codeGen(
        project, request,
        abort_on_truncation=True,
        project_path=work,
        recover_root=unit,
        model_base_url=endpoint,
    ))
    (output / "generation_report.json").write_text(
        json.dumps(report, indent=2, ensure_ascii=False, sort_keys=True) + "\n",
        encoding="utf-8",
    )
    print(f"Generated repository: {work / project}")
    print(f"Generation report: {output / 'generation_report.json'}")


async def architecture_replay(project: str, output: Path) -> None:
    if output.exists():
        raise FileExistsError(f"output already exists: {output}")
    item = selected(project)
    config = read_json(ROOT / item["architecture_unit"] / "model_config.json")
    output.mkdir(parents=True)
    os.environ["METAGPT_PROJECT_ROOT"] = str(output / "runtime")
    sys.path.insert(0, str(FRAMEWORK))
    from metagpt.config2 import Config, config as global_config
    from metagpt.context import Context
    from metagpt.environment import Environment
    from metagpt.provider.openai_api import OpenAILLM
    from metagpt.roles.architect import Architect
    from metagpt.roles.engineer import Engineer
    from metagpt.roles.product_manager import ProductManager
    from metagpt.roles.project_manager import ProjectManager
    from metagpt.team import Team

    global_config.repair_llm_output = False
    remote = Config.from_home("openai.yaml")
    if (remote is None or remote.llm.model != config["requested_model"]
            or str(remote.llm.base_url).rstrip("/") != config["base_url"].rstrip("/")):
        raise RuntimeError("MetaGPT architecture model/configuration differs from selected input")
    remote.llm.max_token = config["max_completion_tokens"]
    remote.llm.stream = config["stream"]
    remote.llm.timeout = config["timeout_seconds"]
    local = Config.default()
    local.llm.base_url = STOP_URL
    local.llm.timeout = 1
    repo_parent = output / "initial_repository"
    repo_parent.mkdir()
    remote.update_via_cli("", project, False, "", 0)
    local.update_via_cli("", project, False, "", 0)
    remote.workspace.path = str(repo_parent)
    local.workspace.path = str(repo_parent)
    original_kwargs = OpenAILLM._cons_kwargs
    original_completion = OpenAILLM._achat_completion
    original_function = OpenAILLM._achat_completion_function

    def gpt5_kwargs(self, messages, timeout=None, **extra):
        kwargs = original_kwargs(self, messages, timeout=timeout, **extra)
        if str(kwargs.get("model", "")) == config["requested_model"]:
            kwargs.pop("max_tokens", None)
            kwargs.pop("temperature", None)
            body = dict(kwargs.get("extra_body") or {})
            body["max_completion_tokens"] = config["max_completion_tokens"]
            kwargs["extra_body"] = body
        return kwargs

    async def completion(self, messages, timeout=None):
        if str(self.config.base_url).rstrip("/") == STOP_URL:
            raise RuntimeError("architecture checkpoint reached before source generation")
        return await original_completion(self, messages, timeout=timeout)

    async def function_completion(self, messages, timeout=None, **kwargs):
        if str(self.config.base_url).rstrip("/") == STOP_URL:
            raise RuntimeError("architecture checkpoint reached before source generation")
        return await original_function(self, messages, timeout=timeout, **kwargs)

    OpenAILLM._cons_kwargs = gpt5_kwargs
    OpenAILLM._achat_completion = completion
    OpenAILLM._achat_completion_function = function_completion
    try:
        context = Context(config=local)
        company = Team(
            context=context,
            env=Environment(context=context, desc=f"{project} / java / small"),
            roles=[ProductManager(config=remote), Architect(config=remote),
                   ProjectManager(config=remote), Engineer(config=local)],
        )
        company.invest(10.0)
        prompt = (ROOT / item["architecture_unit"] / "prompt.txt").read_text(encoding="utf-8")
        repository = repo_parent / project
        await company.run(n_round=1, idea=prompt, auto_archive=False)
        update_architecture_documents(repository, "prd", prompt)
        await company.run(n_round=1, auto_archive=False)
        update_architecture_documents(repository, "system_design", prompt)
        await company.run(n_round=1, auto_archive=False)
        update_architecture_documents(repository, "task", prompt)
        try:
            await company.run(n_round=2, auto_archive=False)
        except RuntimeError as exc:
            if "architecture checkpoint reached" not in str(exc):
                raise
        company.serialize(stg_path=output)
    finally:
        OpenAILLM._cons_kwargs = original_kwargs
        OpenAILLM._achat_completion = original_completion
        OpenAILLM._achat_completion_function = original_function
    team = read_json(output / "team.json")
    todos = team.get("env", {}).get("roles", {}).get("Engineer", {}).get("code_todos")
    if not isinstance(todos, list) or [x.get("i_context", {}).get("filename") for x in todos] != list(SOURCE_FILES):
        raise RuntimeError("new architecture lacks the three-file Engineer task plan")
    print(f"New architecture checkpoint: {output / 'team.json'}")


def docker_replay(project: str, output: Path) -> None:
    import subprocess

    if output.exists():
        raise FileExistsError(f"output already exists: {output}")
    selected(project)
    source = ROOT / "qualified_baselines" / project / "evaluated_repository" / project
    destination = output / project
    shutil.copytree(source, destination)
    subprocess.run([str(EVALUATOR), str(destination)], check=True)
    print(f"Evaluated repository: {destination}")


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--mode", choices=("check", "architecture", "code", "docker"),
                        required=True)
    parser.add_argument("--project", help="Selected pNN project identifier")
    parser.add_argument("--output-dir", type=Path, help="New directory for a replay run")
    parser.add_argument("--model-base-url", help="OpenAI-compatible local code model URL")
    args = parser.parse_args()
    verify()
    if args.mode == "check":
        return
    if not args.project or not args.output_dir:
        parser.error("--project and --output-dir are required for replay")
    output = args.output_dir.expanduser().resolve()
    if args.mode == "code":
        if not args.model_base_url:
            parser.error("--model-base-url is required for code replay")
        code_replay(args.project, output, args.model_base_url)
    elif args.mode == "architecture":
        asyncio.run(architecture_replay(args.project, output))
    else:
        docker_replay(args.project, output)


if __name__ == "__main__":
    main()
