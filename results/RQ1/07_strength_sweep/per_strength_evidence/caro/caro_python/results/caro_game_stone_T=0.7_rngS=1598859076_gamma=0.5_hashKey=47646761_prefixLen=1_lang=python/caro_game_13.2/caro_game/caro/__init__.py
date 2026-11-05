"""
Public API for the Caro Game Implementation.

This module exposes the public contract for clients of the Caro Game.
It imports and re-exports classes and types needed for game construction,
movement, and status inspection, without executing any code at import time.
"""

from ._board import Board
from ._types import Player, Status
from ._move import Move
from ._errors import GameOverError, InvalidMoveError
from ._game import CaroGame


__all__ = [
    "CaroGame",
    "Player", 
    "Status", 
    "Move",
    "InvalidMoveError",
    "GameOverError",
]