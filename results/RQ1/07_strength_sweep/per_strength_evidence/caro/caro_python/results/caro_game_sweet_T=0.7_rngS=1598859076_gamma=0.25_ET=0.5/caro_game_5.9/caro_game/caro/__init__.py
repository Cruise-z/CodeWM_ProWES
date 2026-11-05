"""Public API for the Caro game.

This module exposes the public interface of the Caro game,
including core classes, enums, and exceptions.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Re-export the public API
__all__ = [
    "Board",
    "CaroGame",
    "Move",
    "Player",
    "Status",
    "InvalidMoveError",
    "GameOverError",
]