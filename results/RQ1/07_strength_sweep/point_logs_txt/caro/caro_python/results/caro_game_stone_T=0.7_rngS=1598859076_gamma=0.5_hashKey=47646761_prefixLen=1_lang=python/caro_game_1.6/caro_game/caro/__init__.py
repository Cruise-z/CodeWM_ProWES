"""Public API for the Caro game.

This module exposes the core types and classes needed to interact with the Caro game.
It serves as the primary entry point for users of the caro package.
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