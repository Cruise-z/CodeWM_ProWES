"""
Public API for the Caro (Gomoku) game implementation.

This module exposes the essential components of the Caro game
for external use, including the main game class, player and status
enumerations, move tracking, and error types.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

__all__ = [
    "CaroGame",
    "Player", 
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]