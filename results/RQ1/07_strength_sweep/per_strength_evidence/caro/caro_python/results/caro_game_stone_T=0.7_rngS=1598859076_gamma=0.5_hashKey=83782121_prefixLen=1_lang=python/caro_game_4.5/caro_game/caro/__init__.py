"""Public API for the Caro game package.

This module exports the public interface for the Caro game implementation.
It provides access to core game components including the main engine,
enumerations, move records, and custom exceptions.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Expose the main game class and supporting types
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]