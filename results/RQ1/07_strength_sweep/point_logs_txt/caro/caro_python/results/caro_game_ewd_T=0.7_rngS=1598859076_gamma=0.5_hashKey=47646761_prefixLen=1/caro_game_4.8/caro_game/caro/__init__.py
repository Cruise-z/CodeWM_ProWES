"""
Public API surface for the Caro game implementation.

This module exports all necessary classes, enums, and exceptions that
constitute the public interface of the Caro game package. It serves as the
central point of import for external code interacting with the game engine.

All imports within this module are purely for re-export purposes and must
not trigger any side-effects or environment-specific initialization.
"""

from .errors import InvalidMoveError, GameOverError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Export only what is part of the public contract
__all__ = [
    "CaroGame",
    "Player", 
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError"
]