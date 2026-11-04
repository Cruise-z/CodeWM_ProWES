"""Public API for the Caro game package.

This module exports the public interface of the Caro game,
allowing clients to import and use the main classes and types
without side effects or tight coupling to implementation details.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the main classes and enums for public use
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]