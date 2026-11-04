"""Public API for the Caro game implementation.

This module exposes the core classes and exceptions needed to interact with
the Caro game. It serves as the primary entry point for users of the library.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status

# Expose the main classes and enums for easy import
__all__ = [
    "Board",
    "CaroGame",
    "Move",
    "Player",
    "Status",
    "InvalidMoveError",
    "GameOverError",
    "has_five_or_more",
]