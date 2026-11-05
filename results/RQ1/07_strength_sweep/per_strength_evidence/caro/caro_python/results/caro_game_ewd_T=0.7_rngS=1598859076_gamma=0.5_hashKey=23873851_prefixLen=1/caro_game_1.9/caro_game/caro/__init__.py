"""Public API for the Caro game implementation.

This module exposes the public interface of the Caro game package,
including all necessary classes, enumerations, and exceptions for
game interaction and control.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status

# Export public API symbols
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