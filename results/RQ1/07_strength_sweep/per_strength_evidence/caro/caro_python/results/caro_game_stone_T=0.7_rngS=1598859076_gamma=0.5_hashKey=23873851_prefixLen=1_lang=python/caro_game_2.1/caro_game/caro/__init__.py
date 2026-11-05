"""Public API for the Caro game implementation.

This module exports the public interface for the Caro game, providing
access to the main game engine, enumerations, and exception types.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Expose the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]