"""Public API for the Caro game implementation.

This module exports all necessary classes, enums, and exceptions
that constitute the public interface of the Caro game package.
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
    "InvalidMoveError",
    "GameOverError",
    "has_five_or_more",
]