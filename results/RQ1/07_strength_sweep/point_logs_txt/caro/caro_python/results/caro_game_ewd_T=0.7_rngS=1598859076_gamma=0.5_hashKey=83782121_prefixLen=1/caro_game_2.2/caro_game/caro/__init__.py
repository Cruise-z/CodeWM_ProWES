"""Public API for the Caro game package.

This module exposes the public interface of the Caro game, ensuring
that all necessary classes, enums, and exceptions are available for
external use without causing side effects at import time.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly define what gets imported with "from caro import *"
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]