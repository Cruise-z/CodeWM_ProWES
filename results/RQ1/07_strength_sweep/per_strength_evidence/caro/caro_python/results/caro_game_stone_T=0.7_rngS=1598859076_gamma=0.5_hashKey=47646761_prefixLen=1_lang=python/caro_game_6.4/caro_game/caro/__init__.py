"""
Public API for the Caro (Gomoku) game implementation.

This module exposes the public interface for the Caro game, including
the main CaroGame class, enum types, and custom exceptions.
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
    "GameOverError",
]