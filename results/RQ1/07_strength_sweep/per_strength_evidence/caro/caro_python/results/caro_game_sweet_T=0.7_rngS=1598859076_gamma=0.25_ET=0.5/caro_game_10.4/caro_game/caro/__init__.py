"""Public API for the Caro game.

This module exposes the public interface of the Caro game.
It re-exports essential types, classes, and exceptions for use by users
of the caro package.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Define the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]