"""Public API for the Caro game implementation.

This module exposes the essential classes and types needed to interact with
the Caro game. It ensures a clean interface for game creation, state management,
and move execution without introducing side effects or environment coupling.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Expose the public API symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]