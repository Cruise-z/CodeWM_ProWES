"""CodeIP random-message logits processor and compact detector."""
from __future__ import annotations

import logging
from typing import Any, Dict, Optional

import torch
from transformers import LogitsProcessor, LogitsProcessorList
from ..timing import detection_state_enabled, processor_timing_enabled, synchronized_perf_counter
from .message_model import RandomMessageModel
from .message_model_processor import WmProcessorRandomMessageModel

logger = logging.getLogger("server")
if not logger.handlers:
    logging.basicConfig(level=logging.INFO)


class CodeipLogitsProcessor(LogitsProcessor):
    def __init__(
        self, processor: Optional[Any] = None, *, mode: str = "random",
        tokenizer=None, lm_tokenizer=None, message=None, delta: float = 5.0,
        message_code_len: int = 20, encode_ratio: float = 10.0,
        top_k: int = 1000, gamma: float = 3.0,
        device: Optional[torch.device] = None,
    ):
        if str(mode).strip().lower() != "random":
            raise ValueError("CodeIP mode must be 'random'")
        self._mode = "random"
        if device is not None and not isinstance(device, torch.device):
            try:
                device = torch.device(device)
            except Exception:
                pass
        if processor is None:
            if tokenizer is None:
                raise ValueError("tokenizer required for building random message model")
            lm_tok = lm_tokenizer if lm_tokenizer is not None else tokenizer
            msg_model = RandomMessageModel(
                tokenizer=tokenizer, lm_tokenizer=lm_tok, delta=delta,
                message_code_len=message_code_len,
                device=str(device) if device is not None else "cpu",
            )
            processor = WmProcessorRandomMessageModel(
                message=message or [0], message_model=msg_model,
                tokenizer=tokenizer, encode_ratio=encode_ratio, top_k=top_k,
            )
        self.processor = processor
        self._device = device
        if device is not None:
            self._move_models_to_device(device)
        self._cache_full_ids: Optional[torch.LongTensor] = None
        self._cache_prefix_len: Optional[int] = None
        self._cache_prev_len: Optional[int] = None
        self._finalized_continuation_length: Optional[int] = None
        self._lp_time_s: float = 0.0
        self._lp_calls: int = 0

    def __call__(self, input_ids: torch.LongTensor, scores: torch.FloatTensor) -> torch.FloatTensor:
        timing_enabled = processor_timing_enabled()
        t0 = synchronized_perf_counter(scores) if timing_enabled else 0.0
        try:
            out = self.processor(input_ids, scores)
        except Exception as error:
            logger.exception(
                "[logits processor failed] processor=%s input_ids.shape=%s "
                "scores.shape=%s error=%s: %s",
                self.processor.__class__.__name__, tuple(input_ids.shape),
                tuple(scores.shape), error.__class__.__name__, error,
            )
            raise
        finally:
            if timing_enabled:
                try:
                    self._lp_time_s += float(synchronized_perf_counter(scores) - t0)
                    self._lp_calls += 1
                except Exception:
                    pass
        if not detection_state_enabled():
            return out
        try:
            batch_size, current_length = int(input_ids.shape[0]), int(input_ids.shape[1])
            if batch_size != 1:
                return out
            if self._cache_prev_len is None or current_length <= self._cache_prev_len:
                self._cache_prefix_len = current_length
                self._finalized_continuation_length = None
            self._cache_prev_len = current_length
            self._cache_full_ids = input_ids[0].detach().to("cpu").clone()
        except Exception as error:
            logger.warning("[CodeIP detection cache skipped] error=%s: %s",
                           error.__class__.__name__, error)
        return out

    def finalize_generation_evidence(self, continuation_rows) -> None:
        """Replace cached prefix with the complete generated continuation."""
        if (len(continuation_rows) != 1 or self._cache_full_ids is None
                or self._cache_prefix_len is None):
            return
        continuation = [int(token) for token in continuation_rows[0]]
        prefix = self._cache_full_ids[:int(self._cache_prefix_len)]
        suffix = torch.tensor(continuation, dtype=prefix.dtype)
        self._cache_full_ids = torch.cat((prefix, suffix), dim=0)
        self._cache_prev_len = int(self._cache_full_ids.numel())
        self._finalized_continuation_length = len(continuation)

    def _move_models_to_device(self, device: Any) -> None:
        try:
            device = torch.device(device)
        except Exception:
            pass
        try:
            if isinstance(self.processor, torch.nn.Module):
                self.processor.to(device)
        except Exception:
            pass
        model = getattr(self.processor, "message_model", None)
        if model is None:
            return
        try:
            if isinstance(model, torch.nn.Module):
                model.to(device)
            else:
                model.device = str(device)
        except Exception:
            pass
        for attribute in ("model", "lm_model", "transformer", "encoder"):
            nested = getattr(model, attribute, None)
            if nested is None:
                continue
            try:
                if isinstance(nested, torch.nn.Module):
                    nested.to(device)
                else:
                    nested.device = str(device)
            except Exception:
                pass

    def _encode_len(self) -> Optional[int]:
        message_code_len = getattr(self.processor, "message_code_len", None)
        encode_ratio = getattr(self.processor, "encode_ratio", None)
        if message_code_len is None or encode_ratio is None:
            return None
        try:
            return int(int(message_code_len) * float(encode_ratio))
        except Exception:
            return None

    def _available_message_num(self, generated_len: int) -> Optional[int]:
        encode_len = self._encode_len()
        if encode_len is None or encode_len <= 0:
            return None
        return int(generated_len // encode_len)

    def detect_last(self) -> Dict[str, Any]:
        """Decode complete message blocks and report compact score fields."""
        if self._cache_full_ids is None or self._cache_prefix_len is None:
            raise RuntimeError("No cached sequence for detection. Run generation with this processor first.")
        try:
            generated_ids = self._cache_full_ids[int(self._cache_prefix_len):]
            available = self._available_message_num(int(generated_ids.numel()))
            encode_len = self._encode_len()
            if available is not None and encode_len is not None and encode_len > 0:
                generated_ids = generated_ids[:int(available * encode_len)]
            input_ids = generated_ids.unsqueeze(0)
            model = getattr(self.processor, "message_model", None)
            if model is not None and getattr(model, "device", None) is not None:
                try:
                    input_ids = input_ids.to(model.device, non_blocking=True)
                except Exception:
                    pass
            decoded_message, _ = self.processor.decode_with_input_ids(input_ids, disable_tqdm=True)
            original = None
            if hasattr(self.processor, "message"):
                try:
                    original = self.processor.message.detach().cpu().tolist()
                except Exception:
                    pass
            bit_accuracy = None
            exact_match = None
            if original is not None and available is not None:
                decoded = decoded_message[:available]
                expected = original[:available]
                exact_match = decoded == expected
                if available > 0:
                    correct = sum(int(a == b) for a, b in zip(decoded, expected))
                    bit_accuracy = float(correct / float(available))
                else:
                    bit_accuracy = 0.0
                    exact_match = True
            return {"mode": "random", "available_message_num": available,
                    "bit_accuracy": bit_accuracy, "exact_match": exact_match}
        finally:
            self._cache_full_ids = None
            self._cache_prefix_len = None
            self._cache_prev_len = None

    def timing(self) -> Dict[str, Any]:
        calls = int(self._lp_calls)
        total_s = float(self._lp_time_s)
        return {"lp_total_time_s": total_s, "lp_calls": calls,
                "lp_avg_per_call_us": float(total_s / calls * 1e6) if calls else 0.0}

    def reset_timing(self) -> None:
        self._lp_time_s = 0.0
        self._lp_calls = 0

    def clear_cached(self) -> None:
        self._cache_full_ids = None
        self._cache_prefix_len = None
        self._cache_prev_len = None
        self._finalized_continuation_length = None


def build_codewm(resources, params):
    """Build the CodeIP random-message processor."""
    if str(params.get("mode", "random")).strip().lower() != "random":
        raise ValueError("CodeIP mode must be 'random'")
    tokenizer = resources.tokenizer
    device = resources.device
    delta = float(params.get("delta", 5.0))
    gamma = float(params.get("gamma", 3.0))
    message_code_len = int(params.get("message_code_len", 20))
    encode_ratio = float(params.get("encode_ratio", 10.0))
    method_top_k = int(params.get("top_k", 1000))
    message = params.get("message", [2024])
    if message_code_len <= 0:
        raise ValueError("CodeIP message_code_len must be positive")
    if encode_ratio <= 0.0:
        raise ValueError("CodeIP encode_ratio must be positive")
    if not isinstance(message, (list, tuple)) or not message:
        raise ValueError("CodeIP message must be a non-empty array of integers")
    max_message = (1 << message_code_len) - 1
    if any(isinstance(value, bool) or not isinstance(value, int)
           or value < 0 or value > max_message for value in message):
        raise ValueError("CodeIP message entries must be integer payloads in "
                         f"[0, {max_message}] for message_code_len={message_code_len}")
    watermark_vocab_size = int(resources.component(0).vocab_size)
    if method_top_k <= 0 or method_top_k > watermark_vocab_size:
        raise ValueError("CodeIP top_k must be in the full tokenizer candidate domain: "
                         f"1 <= top_k <= {watermark_vocab_size}")
    if watermark_vocab_size != int(len(tokenizer)):
        raise ValueError("CodeIP watermark component requires the tokenizer_full runtime domain")
    processor = CodeipLogitsProcessor(
        mode="random", tokenizer=tokenizer, lm_tokenizer=tokenizer,
        message=message, delta=delta, message_code_len=message_code_len,
        encode_ratio=encode_ratio, top_k=method_top_k, gamma=gamma, device=device,
    )
    return LogitsProcessorList([processor])


def finalize_codewm_generation_evidence(processor, continuation_rows):
    processor.finalize_generation_evidence(continuation_rows)
