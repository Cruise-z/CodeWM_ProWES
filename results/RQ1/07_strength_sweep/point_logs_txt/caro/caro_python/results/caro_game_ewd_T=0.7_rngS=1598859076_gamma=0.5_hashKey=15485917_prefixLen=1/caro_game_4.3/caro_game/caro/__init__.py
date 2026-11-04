"""Public API for the Caro game.

This module exposes the core types and classes needed to interact with
the Caro game. It serves as the primary入口 for consumers of the package
and ensures a clean, stable interface.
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