"""Public API for the Caro game package.

This module exposes the essential classes and exceptions needed to interact
with the Caro game engine. It serves as the primary interface for users of
the package, providing access to game state, move making, and error handling.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Explicitly export the public API to prevent accidental import of internal modules
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]