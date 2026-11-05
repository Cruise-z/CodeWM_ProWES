"""Public API for the Caro game implementation.

This module exposes the essential classes and types needed to interact with
the Caro game. It serves as the primary interface for users of the caro package.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly define what gets exported when someone does `from caro import *`
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]