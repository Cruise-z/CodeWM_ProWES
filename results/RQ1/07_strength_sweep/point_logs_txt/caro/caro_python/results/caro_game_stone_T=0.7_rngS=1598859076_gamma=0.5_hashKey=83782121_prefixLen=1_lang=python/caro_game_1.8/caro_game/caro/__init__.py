"""Public API for the Caro game package.

This module exports the essential classes and exceptions needed to interact
with the Caro game. It serves as the primary interface for users of the package
and ensures that only necessary components are exposed.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the main classes and enums for convenient access
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]