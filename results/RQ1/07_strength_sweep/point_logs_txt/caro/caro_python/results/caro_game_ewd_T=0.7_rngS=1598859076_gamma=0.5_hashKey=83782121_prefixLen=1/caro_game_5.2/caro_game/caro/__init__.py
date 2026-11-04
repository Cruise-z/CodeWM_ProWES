"""
Public API for the Caro game implementation.

This module provides the public interface for the Caro game, exposing
the essential classes and exceptions needed to interact with the game.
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