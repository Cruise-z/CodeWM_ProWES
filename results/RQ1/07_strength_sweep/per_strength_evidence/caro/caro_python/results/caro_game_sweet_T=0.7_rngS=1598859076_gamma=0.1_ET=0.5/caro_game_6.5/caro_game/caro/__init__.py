"""Public API for the Caro game package.

This module serves as the primary entry point for the Caro game.
It exports all necessary classes, enums, and exceptions for use
by clients of the package. No side effects or environmental
dependencies are introduced at import time.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Public API exports
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]