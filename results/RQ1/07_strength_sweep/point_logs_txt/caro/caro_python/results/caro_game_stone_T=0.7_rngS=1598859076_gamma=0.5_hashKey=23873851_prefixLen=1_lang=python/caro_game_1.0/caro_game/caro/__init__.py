"""Public API for the Caro game implementation.

This module exposes the essential classes and exceptions needed to interact
with the Caro game. It serves as the primary interface for users of the library
and ensures a consistent and stable API surface.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the main game class and supporting types
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]