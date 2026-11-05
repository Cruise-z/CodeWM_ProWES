"""Public API for the Caro game implementation.

This module exposes the essential types and classes needed to interact with
the Caro game. It ensures a consistent interface and avoids importing
environment-dependent modules or executing side effects at import time.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose core game elements for public usage
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]