"""Public API for the Caro game.

This module exposes the public interface for the Caro game implementation.
It imports and re-exports the essential classes and exceptions needed
by users of the library, ensuring a clean and consistent API.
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
    "Board",
]