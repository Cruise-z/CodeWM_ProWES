"""Public API for the Caro game implementation.

This module exposes the public interface of the Caro game package,
ensuring that all necessary components are available for game usage
without causing side effects during import.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the main game components at package level
__all__ = [
    "Board",
    "CaroGame",
    "Move",
    "Player",
    "Status",
    "InvalidMoveError",
    "GameOverError",
]