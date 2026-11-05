"""Public API for the Caro game.

This module exposes the public interface of the Caro game package,
including core types, classes, and exceptions.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Define the public API surface
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]