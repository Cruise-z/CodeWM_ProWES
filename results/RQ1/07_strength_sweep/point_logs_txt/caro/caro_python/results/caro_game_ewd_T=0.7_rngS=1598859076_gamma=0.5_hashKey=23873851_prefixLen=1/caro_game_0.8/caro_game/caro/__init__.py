"""Public API for the Caro game implementation.

This module exposes the essential classes and exceptions needed to interact
with the Caro game. It serves as the primary interface for users of the library,
providing access to game state, moves, and error handling without executing
any side effects at import time.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the public API
__all__ = [
    "Board",
    "CaroGame",
    "Move",
    "Player",
    "Status",
    "InvalidMoveError",
    "GameOverError",
]