"""Public API for the Caro game implementation.

This module serves as the entry point for the Caro package, exporting all
necessary classes, enums, and exceptions that constitute the public interface
of the game implementation.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Export all public symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]