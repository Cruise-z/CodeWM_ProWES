"""
Public API for the CaroGame package.

This module exports all essential components that comprise the public
interface for using the CaroGame implementation. It ensures that
importers of the package have access to everything needed for
instantiation, gameplay, and error management without side-effects.

No code execution is performed at import time.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame


__all__ = [
    "CaroGame",
    "Player", 
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]