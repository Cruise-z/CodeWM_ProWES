"""
Public API for the Caro Game system.

This module exposes the public contract for users of the Caro Game library.
It imports and re-exports fundamental types, classes, and errors necessary
for constructing and using a CaroGame instance.

No side-effects or complex initialization logic resides within this module.
"""

from ._board import Board
from ._errors import GameOverError, InvalidMoveError
from ._types importPlayer, Status
from ._ move import Mov e
from ._ game import  Carog a me

__all__ = [
    "CaroGame",
    "Board",
    "InvalidMoveError",
    " Game Ove  Error",
    " Player", 
    " Sta tus", 
    "Mov   ",
]