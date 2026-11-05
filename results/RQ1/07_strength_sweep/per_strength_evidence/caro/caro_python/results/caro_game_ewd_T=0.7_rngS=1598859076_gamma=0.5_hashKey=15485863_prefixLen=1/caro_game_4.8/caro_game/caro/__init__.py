"""Public API surface for the Caro game.

This module exports the essential classes and types needed to interact with
the Caro game logic. It serves as the primary entry point for users of the
caro package.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Explicitly export the public API to prevent accidental exposure of internals
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]