"""Public API for the Caro game.

This module exposes the public interface of the Caro game, including
the main game class, enumerations, and exception types.

All imports are purely symbolic and should not trigger execution
at import time.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Public API export
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]