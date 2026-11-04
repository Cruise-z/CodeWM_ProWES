"""Public API for the Caro game package.

This module exports all essential components needed to interact with the Caro game.
It provides access to the main game engine, enumerated types, move records, and
exception classes without executing any code at import time.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status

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