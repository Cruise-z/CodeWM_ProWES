"""Public API for the Caro game.

This module exposes the core types, exceptions, and main game class
used to interact with the Caro game engine.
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