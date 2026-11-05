"""Public API for the Caro game implementation.

This module exposes the public interface of the Caro game, including
the main game engine, enumerations, and error types. It serves as the
single point of import for users of the caro package.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status

# Expose the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
    "has_five_or_more",
    "Board",
]