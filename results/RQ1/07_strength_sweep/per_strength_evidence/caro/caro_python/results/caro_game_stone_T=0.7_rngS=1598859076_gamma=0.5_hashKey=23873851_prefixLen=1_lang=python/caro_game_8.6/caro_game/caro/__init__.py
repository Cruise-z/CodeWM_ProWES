"""Public API for the Caro game implementation.

Exports core classes and enums for game interaction.
"""

from .board import Board
from . errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose core game components at package level
__all__ = [
    "Board",
    "CaroGame",
    "Move",
    "Player",
    "Status",
    "GameOverError",
    "InvalidMoveError",
]