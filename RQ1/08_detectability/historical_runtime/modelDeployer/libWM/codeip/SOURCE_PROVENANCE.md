# CodeIP Runtime Sources

This package provides the random-message CodeIP watermark implementation used by the generation and detection services. It contains the message model, logits processor, standalone generation entry, and the CodeWM integration contract.

The runtime module can be imported from the deployer directory as `libWM.codeip`. The standalone generator can be invoked with `python -m libWM.codeip.run_wm`.
