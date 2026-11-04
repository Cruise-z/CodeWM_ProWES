"""Public API for the Caro game.

This module exposes the core types, exceptions, and main game engine
for importing into other modules or the entry point.
"""

# Import the core domain entities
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