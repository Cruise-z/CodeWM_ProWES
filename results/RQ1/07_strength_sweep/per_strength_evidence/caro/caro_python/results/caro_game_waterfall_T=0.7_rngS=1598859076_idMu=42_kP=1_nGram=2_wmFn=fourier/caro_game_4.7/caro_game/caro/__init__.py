"""Public API for the Caro game.

This module exposes all necessary classes, enums, and exceptions for
interacting with the Caro game. It serves as the main entry point for
the caro package and ensures that no side effects occur during import.
"""

# Import foundational types
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError
from .game import CaroGame

# Expose public API symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]