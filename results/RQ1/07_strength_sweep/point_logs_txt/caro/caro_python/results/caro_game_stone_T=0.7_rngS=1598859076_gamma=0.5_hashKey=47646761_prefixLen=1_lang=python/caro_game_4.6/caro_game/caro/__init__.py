"""Public API for the Caro game package.

This module exports all essential components needed to interact with the Caro game,
including game mechanics, types, and error handling.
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