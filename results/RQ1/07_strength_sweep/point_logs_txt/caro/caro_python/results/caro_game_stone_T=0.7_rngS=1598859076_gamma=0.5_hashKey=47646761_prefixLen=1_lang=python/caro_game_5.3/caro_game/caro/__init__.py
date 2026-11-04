"""
Public API for the Caro (Gomoku) game implementation.

This module exposes the public interface of the Caro game package,
including all essential classes, enums, and exceptions needed to
interact with the game.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

__all__ = [
    "CaroGame",
    "Player", 
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError"
]