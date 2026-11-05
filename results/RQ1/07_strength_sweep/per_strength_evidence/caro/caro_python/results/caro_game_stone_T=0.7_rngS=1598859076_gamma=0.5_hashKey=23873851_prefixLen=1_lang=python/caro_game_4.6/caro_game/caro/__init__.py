"""Public API for the Caro game implementation.

This module exposes the essential classes and types needed to interact with
the Caro game. It serves as the single point of import for users of the library.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status

# Expose the main components of the Caro game
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]