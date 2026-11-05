"""Public API exports for the Caro game implementation.

This module serves as the single entry point for the Caro game package,
exposing all necessary classes, enums, and exceptions to consumers
of the library. No execution happens at import time.
"""

# Export all public API symbols
from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Explicitly define what is exported with __all__ for better IDE support
# and to prevent accidental exposure of internal symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]