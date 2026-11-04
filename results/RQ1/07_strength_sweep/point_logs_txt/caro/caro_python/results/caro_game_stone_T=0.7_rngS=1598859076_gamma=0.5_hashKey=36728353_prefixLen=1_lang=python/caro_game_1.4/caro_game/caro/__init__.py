"""Public API for the Caro game implementation.

This module exposes the essential classes and exceptions needed to interact
with the Caro game. It serves as the primary interface for users of the
caro package, providing access to game state, moves, and errors without
executing any code at import time.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]