"""Public API for the Caro game.

This module exposes the public interface for the Caro game implementation.
It imports and re-exports the core classes and enums to provide a clean
and consistent API for users of the library.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly define what gets imported with "from caro import *"
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]