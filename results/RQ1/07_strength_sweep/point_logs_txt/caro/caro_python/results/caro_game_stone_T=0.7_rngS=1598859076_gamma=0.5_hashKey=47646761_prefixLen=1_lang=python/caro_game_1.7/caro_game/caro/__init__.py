"""Public API for the Caro game.

This module exposes the public interface for the Caro game implementation.
It imports and re-exports the core classes and enums to provide a clean
and consistent API for users of the package.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Explicitly define what gets exported with "from caro import *"
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]