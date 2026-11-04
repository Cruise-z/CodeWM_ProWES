"""Public API for the Caro game package.

This module exports all necessary classes and exceptions for using the Caro game.
It ensures that no side effects occur at import time and maintains a clean
interface for client code.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status

# Expose the public API
__all__ = [
    "Board",
    "CaroGame",
    "Move",
    "Player",
    "Status",
    "has_five_or_more",
    "InvalidMoveError",
    "GameOverError",
]