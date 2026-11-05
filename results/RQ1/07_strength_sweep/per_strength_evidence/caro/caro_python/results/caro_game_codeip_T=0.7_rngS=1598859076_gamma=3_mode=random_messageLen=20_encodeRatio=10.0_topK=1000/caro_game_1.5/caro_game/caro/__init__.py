"""Public API for the Caro game implementation.

This module exposes the core classes and exceptions needed to interact
with the Caro game engine. It serves as the primary entry point for
users of the caro package.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the public API symbols
__all__ = [
    "Board",
    "CaroGame",
    "Move",
    "Player",
    "Status",
    "InvalidMoveError",
    "GameOverError",
]