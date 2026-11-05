"""
Public API for the Caro game implementation.

This module provides the public interface for the Caro game, exposing
the core classes and exceptions needed to interact with the game engine.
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