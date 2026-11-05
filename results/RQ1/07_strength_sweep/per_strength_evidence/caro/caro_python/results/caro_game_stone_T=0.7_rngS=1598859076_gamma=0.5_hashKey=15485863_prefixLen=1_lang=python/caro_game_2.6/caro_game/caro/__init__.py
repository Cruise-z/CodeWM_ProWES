"""Public API for the Caro game package.

This module exports the essential classes and types needed to interact with
the Caro game. It serves as the primary interface for users of the package
and ensures that only necessary components are exposed.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Explicitly export symbols to prevent accidental imports
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]