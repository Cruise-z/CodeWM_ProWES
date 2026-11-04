"""Public API for Caro game.

Exports all necessary classes, enums, and exceptions for client code to use
the Caro game functionality without importing internals.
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