"""Public API for the Caro game.

This module exposes the public interface for the Caro game implementation.
It re-exports all necessary types, classes, and exceptions to allow users
to interact with the game without needing to know the internal structure.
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