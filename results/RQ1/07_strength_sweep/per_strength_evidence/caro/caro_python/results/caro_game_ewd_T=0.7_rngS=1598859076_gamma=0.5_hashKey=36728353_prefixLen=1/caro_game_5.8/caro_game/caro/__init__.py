"""Public API export for the Caro game package.

This module serves as the single entry point for the Caro game
components, exporting all necessary classes, enums, and exceptions
that constitute the public interface.

The exports are carefully chosen to avoid side effects during
import, ensuring that the module can be imported without
executing code or creating unintended dependencies.
"""

# Export all public symbols defined in submodules
# This ensures a clean and consistent API surface
# while avoiding direct imports that might cause
# issues with the import order or circular references

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Ensure that the module doesn't execute any logic at import time
# by explicitly defining what is exported with __all__

__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]