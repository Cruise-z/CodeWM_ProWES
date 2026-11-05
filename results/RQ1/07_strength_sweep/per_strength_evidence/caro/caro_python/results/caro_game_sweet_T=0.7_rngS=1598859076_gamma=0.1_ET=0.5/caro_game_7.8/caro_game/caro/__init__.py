"""Public API for the Caro game.

This module serves as the primary entry point for the Caro game.
It exposes all necessary classes, enums, and exceptions forgame interaction.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Import aliases for convenience
__all__ = [
    "Board",
    "CaroGame",
    "Move",
    "Player",
    "Status",
    "GameOverError",
    "InvalidMoveError",
]