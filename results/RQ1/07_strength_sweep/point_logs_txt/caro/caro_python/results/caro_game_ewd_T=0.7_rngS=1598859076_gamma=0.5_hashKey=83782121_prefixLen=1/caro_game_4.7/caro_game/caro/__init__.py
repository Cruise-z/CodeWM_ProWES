"""
Public API for the Caro game implementation.

This module provides the public interface for the Caro game, exposing all
necessary classes, enums, and exceptions for external use. It serves as the
single point of import for users of the caro package.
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