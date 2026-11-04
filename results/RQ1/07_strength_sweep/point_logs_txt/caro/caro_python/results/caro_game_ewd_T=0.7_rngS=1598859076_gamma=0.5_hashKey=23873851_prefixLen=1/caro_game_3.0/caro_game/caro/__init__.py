"""Public API for the Caro game implementation.

This module exposes the public interface of the Caro game package,
ensuring that all necessary components are available for external use
without causing side effects during import.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the main classes and enums for convenient access
__all__ = [
    "Board",
    "CaroGame",
    "Move",
    "Player",
    "Status",
    "GameOverError",
    "InvalidMoveError",
]