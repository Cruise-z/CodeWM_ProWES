"""Public API for the Caro game package.

This module exposes the public interface of the Caro game.
It includes the main game engine, enumerations, move records,
and custom exceptions for use by clients and tests.
"""

from ._board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Import here to avoid circular dependency issues
# These are the public symbols that clients can import directly from caro
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]