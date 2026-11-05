"""Public API for the Caro game implementation.

This module exposes the essential classes and types needed to interact
with the Caro game. It ensures a clean interface for consumers while
keeping implementation details contained within the package.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the main game components for easy import
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
    "Board",
]