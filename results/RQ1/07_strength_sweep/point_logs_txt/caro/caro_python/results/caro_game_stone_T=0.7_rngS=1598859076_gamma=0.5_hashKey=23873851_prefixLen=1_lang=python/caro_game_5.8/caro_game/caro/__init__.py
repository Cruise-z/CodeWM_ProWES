"""Public API for the Caro game implementation.

This module exposes the essential types and classes needed to interact
with the Caro game. It ensures a clean interface for consumers of the
caro package without executing code at import time.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose core game elements publicly
__all__ = [
    "Board",
    "CaroGame",
    "Move",
    "Player",
    "Status",
    "InvalidMoveError",
    "GameOverError",
]