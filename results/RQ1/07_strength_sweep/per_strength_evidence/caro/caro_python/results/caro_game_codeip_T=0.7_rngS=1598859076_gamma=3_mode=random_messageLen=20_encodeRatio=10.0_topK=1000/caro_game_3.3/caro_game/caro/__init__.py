"""Public API for the Caro game package.

This module exports all necessary classes and exceptions
that constitute the public interface of the Caro game library.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Expose the public API symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]