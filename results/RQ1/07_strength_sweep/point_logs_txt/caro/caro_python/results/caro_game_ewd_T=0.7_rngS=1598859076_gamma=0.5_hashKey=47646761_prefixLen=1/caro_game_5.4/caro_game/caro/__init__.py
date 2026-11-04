"""
Public API surface for the Caro game implementation.

This module exports all the public classes, enums, and exceptions that
constitute the Caro game's interface. It serves as the primary entry point
for clients of the library and must not perform any side-effects on import.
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