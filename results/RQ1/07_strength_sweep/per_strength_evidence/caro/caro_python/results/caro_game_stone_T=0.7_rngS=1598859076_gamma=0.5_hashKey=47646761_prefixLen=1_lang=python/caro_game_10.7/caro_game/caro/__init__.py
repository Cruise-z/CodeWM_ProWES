"""
Public API for the CaroGame implementation.

This module exports all essential components that comprise the
public interface for using the CaroGame engine. It ensures that
users of the package have access to everything needed to create
 games, play moves, and query game state.

No side-effects are introduced at import time; this module only
performs symbolic binding.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types importPlayer, Status

__all__ = [
    "CaroGame",
    "InvalidMoveError",
    "GameOverError",
    "Move",
    "Player", 
    "Status"
]