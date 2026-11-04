"""Public API for the Caro game package.

This module exports all necessary classes and exceptions for using the Caro game.
It serves as the single point of import for client code and ensures that
no side effects occur at import time.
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