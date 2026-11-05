"""
Public API for the CaroGame implementation.

This module exports all essential components that comprise the public
interface for using the CaroGame. It serves as the primary entry point
for clients of the library, exposing the fundamental classes, enums,
and exceptions needed for game interactions.

No side-effects are allowed at import time.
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