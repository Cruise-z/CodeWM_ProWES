"""CodeWM contract for CodeIP random-message watermarking."""
from processors import (
    DetectionScoreDirection, DecodeAnchor, DecodeOrder,
    FrameworkComponent, MethodDecodeContract, MethodDetectionContract,
    MethodDetectionMode, MethodIntegrationPlugin, MethodParameterContract,
    MethodResourceContract, OutOfDomainPolicy, ScoreDomain, SupportEffect,
    VocabDomain,
)
from .codeipLP import build_codewm, finalize_codewm_generation_evidence

CODEWM_INTEGRATION = MethodDecodeContract(
    name="codeip", variant="random", components=("watermark",),
    component_orders=(DecodeOrder.between(DecodeAnchor.HOST_PROCESSORS,
                                         DecodeAnchor.TEMPERATURE),),
    component_resources=(MethodResourceContract(
        vocab_domain=VocabDomain.TOKENIZER_FULL,
        score_domain=ScoreDomain.MODEL_OUTPUT_LOGITS,
        support_effect=SupportEffect.PRESERVE,
        out_of_domain_policy=OutOfDomainPolicy.PASS_THROUGH,
    ),),
)

CODEWM_PLUGIN = MethodIntegrationPlugin(
    contract=CODEWM_INTEGRATION,
    builder=build_codewm,
    required_framework_components=(FrameworkComponent.TOKENIZER,
                                   FrameworkComponent.DEVICE),
    parameter_contract=MethodParameterContract(accepted=(
        "mode", "language", "delta", "gamma", "message_code_len",
        "encode_ratio", "top_k", "message",
    )),
    detection_contract=MethodDetectionContract(
        mode=MethodDetectionMode.PROCESSOR_STATE,
        score_fields=("bit_accuracy",),
        score_direction=DetectionScoreDirection.HIGHER,
    ),
    generation_evidence_finalizer=finalize_codewm_generation_evidence,
)
