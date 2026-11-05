"""Public API for the Caro game.

This module serves as the entry point for the Caro game library, exporting
all necessary types, classes, and exceptions for client usage. It ensures
a clean and consistent interface without side effects.
"""

# Import foundational types
from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Explicitly export all public symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]