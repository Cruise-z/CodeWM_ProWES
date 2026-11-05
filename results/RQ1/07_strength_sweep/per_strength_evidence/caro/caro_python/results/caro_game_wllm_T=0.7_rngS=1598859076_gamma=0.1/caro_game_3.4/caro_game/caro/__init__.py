"""Public API for the Caro game package.

This module exports all necessary classes and exceptions for using the Caro game.
It serves as the primary interface for clients of the caro package.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Explicitly expose the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]