"""Public API for the Caro game.

This module exposes the public interface of the Caro game, including
the main game class, enumerations, and exception types.

All imports are done at the module level to avoid circular dependencies
and ensure clean API exposure.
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