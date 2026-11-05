"""Public API for the Caro game package.

This module exposes the public interface of the Caro game.
It includes the main game engine, enumerations, move records, and exception types.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .rules import has_five_or_more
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