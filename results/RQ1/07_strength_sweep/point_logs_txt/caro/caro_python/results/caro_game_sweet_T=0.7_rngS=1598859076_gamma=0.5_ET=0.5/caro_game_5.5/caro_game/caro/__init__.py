"""Public API for the Caro game implementation.

This module exposes the core classes and types needed to interact with the Caro game.
It serves as the primary interface for users of the caro package, providing access to
the game engine, enumerations, and error types without any side effects.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]