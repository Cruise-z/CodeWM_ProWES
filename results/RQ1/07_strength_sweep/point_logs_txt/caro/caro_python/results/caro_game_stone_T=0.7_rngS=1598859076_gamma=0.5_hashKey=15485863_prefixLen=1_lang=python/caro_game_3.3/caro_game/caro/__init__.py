"""Public API for the Caro game.

This module exposes the core classes and exceptions needed to interact with
the Caro game engine. It serves as the primary interface for users of the
caro package.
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