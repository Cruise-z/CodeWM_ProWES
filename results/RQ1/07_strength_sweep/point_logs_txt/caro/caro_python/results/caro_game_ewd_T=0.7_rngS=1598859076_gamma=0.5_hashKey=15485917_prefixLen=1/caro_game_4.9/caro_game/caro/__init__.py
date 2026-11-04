"""Public API for the Caro game.

This module exposes the core types, exceptions, and game engine
for the Caro game. It serves as the primary interface for
users of the caro package.
"""

# Import and expose the core types
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError
from .game import CaroGame

# Explicitly define what gets exported
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]