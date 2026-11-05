"""
Public API for the Caro Game Implementation.

This module exposes the essential components of the Caro Game
for external use, including the primary game class, player and
status enums, Move data class, and custom exceptions.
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