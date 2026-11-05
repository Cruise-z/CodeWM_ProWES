"""Public API for the Caro gameimplementation.

This module exposes the primary classes and exceptions needed to interact
with the Caro game engine. It serves as the sole entry point for
external code to utilize the game's functionality without direct module imports.
"""

from ..board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]