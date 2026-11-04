"""Public API for the Caro game.

This module exposes the public interface for the Caro game implementation.
It re-exports all necessary types, classes, and exceptions to provide
a clean and consistent API for users of the caro package.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly define what gets exported with 'from caro import *'
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]