"""Public API for the Caro game package.

This module serves as the primary出口 for the caro package,
exporting all necessary classes, enums, and exceptions for use
by external applications and tests.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status

# Public API exposition
__all__ = [
    "Board",
    "CaroGame",
    "GameOverError",
    "InvalidMoveError",
    "Move",
    "Player",
    "Status",
    "has_five_or_more",
]