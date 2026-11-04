"""Public API for the Caro game.

This module exposes the core types and classes needed to interact with the Caro game.
It serves as the main entry point for users of the library, providing access to all
essential functionality without any side effects.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the public API symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]