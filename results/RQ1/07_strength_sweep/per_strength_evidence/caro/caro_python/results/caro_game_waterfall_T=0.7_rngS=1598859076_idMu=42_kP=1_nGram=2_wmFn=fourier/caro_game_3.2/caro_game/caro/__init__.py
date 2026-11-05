"""Public API for the Caro game.

This module exposes all necessary classes, enums, and exceptions for
interacting with the Caro game implementation. It serves as the main
entry point for users of the package and ensures a consistent interface.
"""

# Import and export foundational types
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError
from .game import CaroGame

# Explicitly define what gets exported when someone does `from caro import *`
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]