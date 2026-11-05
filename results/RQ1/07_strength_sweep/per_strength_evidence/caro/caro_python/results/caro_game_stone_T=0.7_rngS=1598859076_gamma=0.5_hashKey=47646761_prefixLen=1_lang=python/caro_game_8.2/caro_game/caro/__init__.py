"""
Public API for the Caro (Gomoku) game implementation.

This module exposes the essential components of the CaroGame system
for external usage. It serves as the primary interface for clients
of the library, including the runtime entry point (Main.py) and tests.

All imports within this module are purely for re-export and must not
introduce any side-effects or dependencies that break the package's
clean separation of concerns.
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