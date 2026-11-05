"""
Public API for the Caro game implementation.

This module exposes the essential components of the Caro game
for external use, including the primary game class, enums, and
exception types. It serves as the entry point for importing
the caro package's public interface.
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