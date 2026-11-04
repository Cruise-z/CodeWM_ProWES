"""Public API for the Caro game.

This module exposes all necessary classes and exceptions for interacting with
the Caro game engine. It serves as the sole entry point for external code to
use the Caro game functionality.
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