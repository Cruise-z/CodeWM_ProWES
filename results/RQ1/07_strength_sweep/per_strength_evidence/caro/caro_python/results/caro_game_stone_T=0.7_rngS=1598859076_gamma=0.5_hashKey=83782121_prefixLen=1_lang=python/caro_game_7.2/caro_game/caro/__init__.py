"""
Public API for the Caro game package.

This module re-exports the core classes and enumerations
so they can be imported directly from the 'caro' package.
"""

from .errors import InvalidMoveError, GameOverError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Expose the public API
__all__ = [
    "CaroGame",
    "Player", 
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError"
]