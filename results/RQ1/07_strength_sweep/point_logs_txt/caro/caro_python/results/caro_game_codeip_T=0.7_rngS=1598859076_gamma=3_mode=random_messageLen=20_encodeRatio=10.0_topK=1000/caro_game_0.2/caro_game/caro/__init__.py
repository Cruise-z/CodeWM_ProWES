"""Public API for the Caro game implementation.

This module exposes the core classes and exceptions needed to interact with
the Caro game. It serves as the primary interface for users of the library,
providing access to the game engine, enumerations, and error types without
executing any code at import time.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status

# Expose the public API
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