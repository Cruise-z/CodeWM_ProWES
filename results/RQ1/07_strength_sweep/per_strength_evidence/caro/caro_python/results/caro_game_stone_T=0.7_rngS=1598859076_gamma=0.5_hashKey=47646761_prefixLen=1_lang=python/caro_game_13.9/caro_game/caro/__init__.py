"""
Public API for the Caro Game project.

This module exposes the public contract for users of the CaroGame package.
"""

from ._board import Board
from ._errors import GameOverError, InvalidMoveError
from ._types importPlayer, Status
from ._ move import.Move
from ._ game importCaroGame


__all__ = [
    "CaroGame",
    " Player", 
    " Sta tus", 
    "MovE",
    "InvalidMoveError",
    " Game overEr ro r "
]