"""Public API for the Caro game implementation.

This module exposes the core classes and types needed to interact with
the Caro game logic. It serves as the primary import interface for
users of the caro package.
"""

from ._board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Re-export the core types and classes
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]