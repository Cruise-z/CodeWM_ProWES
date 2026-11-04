"""Public API for the Caro game implementation.

This module exposes the public interface of the Caro game package,
including all necessary classes, enumerations, and exception types
without executing any code at import time.
"""

from .errors import InvalidMoveError, GameOverError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Expose all public symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]