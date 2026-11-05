"""
Public API for the Caro Game Implementation.

This module exposes the public contract for users of the Caro Game library.
It imports and re-exports fundamental types, classes, and errors necessary
for constructing and using a CaroGame instance.

No side-effects or complex initialization logic resides within this module.
"""

from ._types import Player, Status
from ._move import Move
from ._game import CaroGame
from ._errors import InvalidMoveError, GameOverError


__all__ = [
    "CaroGame",
    "Player", 
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]