"""Public API for the Caro game package.

This module serves as the entry point for the Caro game package,
exposing the core types and classes needed to interact with the game.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Expose the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]