"""Public API for the Caro game implementation.

This module exposes the essential types and classes
required to interface with the Caro game engine,
ensuring no side effects upon import.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Expose all public API elements
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]