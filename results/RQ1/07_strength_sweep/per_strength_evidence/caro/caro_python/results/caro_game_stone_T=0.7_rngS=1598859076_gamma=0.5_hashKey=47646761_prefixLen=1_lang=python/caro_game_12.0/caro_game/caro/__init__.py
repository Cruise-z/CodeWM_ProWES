"""
Public API for the Caro Game implementation.

This module exposes the public classes and types needed by users
of the CaroGame package. It serves as the primary entry point
for consuming the library while keeping internal implementation
details hidden.
"""

from ._board import Board
from ._errors import GameOverError, InvalidMoveError
from ._types import Player, Status
from ._move import Move
from ._game import CaroGame


# Export publicAPIsymbols
__all__ = [
    "CaroGame",
    "Board",
    "Player", 
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]