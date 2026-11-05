"""
Public API for the Caro Game Implementation.

This module exposes the public contract for users of the Caro Game library.
It imports and re-exports fundamental types, classes, and errors to provide
an organized namespace for game interactions.
"""

from ._types import Player, Status
from ._move import Move
from ._errors import InvalidMoveError, GameOverError
from ._game import CaroGame


__all__ = [
    "CaroGame",
    "Player", 
    "Status", 
    "Move",
    "InvalidMoveError",
    "GameOverError",
]