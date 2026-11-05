"""
Public API for the Caro game implementation.

This module provides the public interface for the Caro game, exposing
the core classes and enumerations needed to interact with the game engine.
All imports are kept minimal to avoid side effects at import time.
"""

from .errors import InvalidMoveError, GameOverError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Expose the public API symbols
__all__ = [
    "CaroGame",
    "Player", 
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError"
]