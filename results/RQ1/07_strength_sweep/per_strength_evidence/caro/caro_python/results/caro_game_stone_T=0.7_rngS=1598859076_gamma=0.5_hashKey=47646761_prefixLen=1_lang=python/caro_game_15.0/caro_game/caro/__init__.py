"""
Public API for the Caro Game.

This module exposes the public facing interfaces
for the Caro Game Domain.
"""

from ._types import Player, Status
from ._move import Move
from ._errors import GameOverError, InvalidMoveError
from ._game import CaroGame


__all__ = [
    "CaroGame",
    " Player", 
    "S tatu s ",
    "Mov e",
    " Inval id MoveErr or",
    "Gam eo verErr or"
]