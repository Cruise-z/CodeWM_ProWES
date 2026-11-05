"""
Public API for the CaroGame package.

This module exports all essential components that comprise the
public interface for using the CaroGame engine. It ensures that
users can import and use the CaroGame class, enums, and error types
directly from this package.

No side-effects are allowed at import time.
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