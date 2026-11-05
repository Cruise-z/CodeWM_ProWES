"""Public API for the Caro game implementation.

This module serves as the entry point for the Caro game package, exposing
the essential classes and exceptions needed to interact with the game engine.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Expose all public symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]