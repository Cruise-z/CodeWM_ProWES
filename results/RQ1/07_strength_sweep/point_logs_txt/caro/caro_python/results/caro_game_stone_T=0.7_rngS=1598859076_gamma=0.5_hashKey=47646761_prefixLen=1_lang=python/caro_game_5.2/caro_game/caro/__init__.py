"""
Public API for the Caro game implementation.

This module exposes the public interface for the Caro game,
including all essential classes, enums, and exceptions needed
for interaction with the game engine.
"""

from .errors import InvalidMoveError, GameOverError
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