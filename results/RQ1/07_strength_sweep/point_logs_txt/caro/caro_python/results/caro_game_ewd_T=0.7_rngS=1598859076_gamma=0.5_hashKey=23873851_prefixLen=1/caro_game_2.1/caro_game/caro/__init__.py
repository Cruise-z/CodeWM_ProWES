"""Public API for the Caro game implementation.

This module exposes the public interface of the Caro game package,
including all essential classes, enumerations, and exceptions needed
to interact with the game engine.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status

# Expose the main components of the Caro game API
__all__ = [
    "Board",
    "CaroGame",
    "Move",
    "Player",
    "Status",
    "has_five_or_more",
    "GameOverError",
    "InvalidMoveError",
]