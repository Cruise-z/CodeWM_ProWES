"""
Public API for the Caro game implementation.

This module provides the public interface for the Caro game, exposing
the core classes and enumerations needed to interact with the game.
All functionality is imported and re-exported here to create a clean
and consistent API for users of the caro package.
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
    "GameOverError",
]