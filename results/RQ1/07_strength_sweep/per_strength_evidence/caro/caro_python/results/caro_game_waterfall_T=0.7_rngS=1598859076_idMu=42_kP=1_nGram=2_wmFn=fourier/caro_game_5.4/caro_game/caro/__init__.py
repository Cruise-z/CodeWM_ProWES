"""Public API for the Caro game.

This module exposes all necessary classes, enums, and exceptions for
interacting with the Caro game. It serves as the main entry point for
the library and ensures that no side effects occur during import.
"""

# Import foundational types
from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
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