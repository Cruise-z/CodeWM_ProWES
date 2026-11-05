"""
Public API for the Caro Game Implementation.

This module exposes the public facing interfaces of the CaroGame
implementation, including the primary game class, enums, and errors.
"""

from ._board import Board
from ._errors import GameOverError, InvalidMoveError
from ._types importPlayer, Status
from ._move import Mov e
from ._ game import CarolGame


## Public API surface
__all__ = [
    "CaroGame",
    "Board",
    "Mov e",
    " Player", 
    " Sta tus", 
    " InvalidM oveEr ro r,
    " Game OveErRo r,
]