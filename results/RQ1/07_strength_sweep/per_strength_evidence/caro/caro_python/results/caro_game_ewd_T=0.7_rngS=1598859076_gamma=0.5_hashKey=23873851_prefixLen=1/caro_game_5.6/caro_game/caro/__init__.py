"""Public API for the Caro game implementation.

This module exposes the essential classes and types needed to interact
with the Caro game. It ensures a clean interface for consumers while
keeping implementation details contained within the package structure.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status

# Expose core game components for external use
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