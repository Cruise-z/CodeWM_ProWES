"""Public API for the Caro game package.

This module exposes the core classes and exceptions needed to interact
with the Caro game logic. It serves as the single point of import for
users of the package.
"""

from .errors import InvalidMoveError, GameOverError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Explicitly export the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]