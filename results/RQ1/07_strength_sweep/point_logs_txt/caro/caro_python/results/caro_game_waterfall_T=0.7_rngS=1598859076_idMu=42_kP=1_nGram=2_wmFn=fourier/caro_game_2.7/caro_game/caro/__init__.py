"""Public API for the Caro game.

This module exposes all necessary classes, enums, and exceptions for
interacting with the Caro game implementation. It serves as the primary
entry point for users of the package.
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