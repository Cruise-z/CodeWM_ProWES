"""Public API for the Caro game package.

This module exports all necessary classes and exceptions for using the Caro game.
It serves as the single point of import for client code while maintaining
a clean separation of concerns.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status

# Explicitly define what gets exported with 'from caro import *'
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