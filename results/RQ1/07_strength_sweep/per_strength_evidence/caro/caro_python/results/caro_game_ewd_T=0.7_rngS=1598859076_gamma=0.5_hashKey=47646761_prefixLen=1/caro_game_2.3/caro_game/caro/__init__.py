"""Public API for the Caro game package.

This module exports all necessary classes and exceptions for using the Caro game.
It serves as the primary interface for clients of the package.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]