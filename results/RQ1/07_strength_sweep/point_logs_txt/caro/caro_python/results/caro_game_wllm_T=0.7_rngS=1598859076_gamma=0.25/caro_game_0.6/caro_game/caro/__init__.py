"""Public API for the Caro game.

This module exposes the core types and classes needed to interact with the Caro game.
It serves as the sole entry point for external code to access the game's functionality.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly define what gets exported
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]