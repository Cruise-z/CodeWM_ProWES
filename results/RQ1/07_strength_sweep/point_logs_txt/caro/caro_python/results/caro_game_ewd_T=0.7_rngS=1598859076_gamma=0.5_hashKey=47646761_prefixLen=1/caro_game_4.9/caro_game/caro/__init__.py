"""
Public API surface for the Caro game implementation.

This module exports all necessary classes, enums, and exceptions that
constitute the public interface of the Caro game package. It serves as the
central point of import for external code interacting with the game engine.

All imports within this module are purely for re-export and do not introduce
side effects or dependencies beyond the basic package structure.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

__all__ = [
    "CaroGame",
    "Player", 
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]