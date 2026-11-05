"""
Public API exports for the Caro game implementation.

This module re-exports the public interface of the Caro game, providing
access to the main classes, enums, and exceptions needed to interact with
the game engine.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the public API
__all__ = [
    "CaroGame",
    "Player", 
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError"
]