"""Public API for the Caro game.

This module exposes the public interface of the Caro game implementation.
It imports and re-exports all necessary components to allow clients to
interact with the game without needing to know the internal structure.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the main game components for easy import
__all__ = [
    "Board",
    "CaroGame",
    "Move",
    "Player",
    "Status",
    "InvalidMoveError",
    "GameOverError",
]