"""Public API for the Caro game package.

This module exports all necessary classes and exceptions for using
the Caro game engine. It serves as the primary interface for
clients of the caro package.
"""

from .board import Board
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