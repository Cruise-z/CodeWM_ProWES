"""Public API for the Caro game package.

This module exposes the public interface of the Caro game package,
ensuring that all necessary classes and exceptions are importable
without side effects or environmental coupling.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]