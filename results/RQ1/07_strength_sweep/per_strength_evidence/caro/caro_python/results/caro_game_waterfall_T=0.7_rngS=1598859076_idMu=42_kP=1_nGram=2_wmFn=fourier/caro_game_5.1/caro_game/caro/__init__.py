"""Public API for the Caro game.

This module exposes all necessary classes, enums, and exceptions for
interacting with the Caro game. It serves as the main entry point for
users of the package and ensures a consistent interface.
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