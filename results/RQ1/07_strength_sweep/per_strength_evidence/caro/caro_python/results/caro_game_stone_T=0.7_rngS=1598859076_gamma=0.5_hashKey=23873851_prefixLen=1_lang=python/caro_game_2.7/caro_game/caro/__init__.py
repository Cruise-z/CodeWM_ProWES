"""Public API for the Caro game implementation.

This module serves as the entry point for the Caro game package,
exposing all necessary classes, enums, and exceptions for external use.
It ensures a clean interface without side effects or environment coupling.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status

# Expose the public API symbols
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