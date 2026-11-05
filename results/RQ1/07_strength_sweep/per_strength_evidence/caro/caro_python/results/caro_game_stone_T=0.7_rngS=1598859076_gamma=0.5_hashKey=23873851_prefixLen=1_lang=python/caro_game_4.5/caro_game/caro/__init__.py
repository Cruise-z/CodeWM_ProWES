"""Public API for the Caro game implementation.

This module exposes the essential classes and types needed to interact with
the Caro game. It ensures a clean interface for game creation, state management,
and move execution without introducing side effects or environment coupling.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .rules import has_five_or_more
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