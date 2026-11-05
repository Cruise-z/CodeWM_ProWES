"""Public API for the Caro game implementation.

This module exports the public interface for the Caro game, including
the main game engine, enumerations, move records, and custom exceptions.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Export all public symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]