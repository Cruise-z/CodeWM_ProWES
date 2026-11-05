"""
Public API for the Caro Game Implementation.

This module exposes the public classes and types
that constitute the Caro Game's public interface.
Importation should not produce any_side-effects
and no execution is performed at import time.
"""

from ._board import Board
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