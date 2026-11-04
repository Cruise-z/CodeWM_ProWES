"""
Public API for the Caro (Five-in-a-row) game implementation.

This module exposes the public interface of the caro package,
ensuring that all necessary classes and exceptions are available
for users of the library.
"""

from .board import Board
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