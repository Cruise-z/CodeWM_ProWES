"""Public API for the Caro game implementation.

This module exposes the core classes and exceptions needed to interact with
the Caro game. It serves as the primary interface for users of the caro package.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status

# Expose the main components of the Caro game API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]