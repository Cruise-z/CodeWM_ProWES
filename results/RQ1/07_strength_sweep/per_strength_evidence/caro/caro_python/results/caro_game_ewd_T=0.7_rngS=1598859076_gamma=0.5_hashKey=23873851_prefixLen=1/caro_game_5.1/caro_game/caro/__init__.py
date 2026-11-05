"""Public API for the Caro game implementation.

This module exposes the essential classes and types needed to interact with
the Caro game. It ensures a clean interface for consumers while preventing
side effects during import.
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