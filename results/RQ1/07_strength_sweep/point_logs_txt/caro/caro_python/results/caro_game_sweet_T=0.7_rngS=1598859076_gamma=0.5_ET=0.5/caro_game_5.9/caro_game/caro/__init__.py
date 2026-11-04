"""Public API for the Caro game implementation.

This module exposes the core classes and exceptions
that form the public interface of the Caro game.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Re-export the core types and classes for convenient access
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]