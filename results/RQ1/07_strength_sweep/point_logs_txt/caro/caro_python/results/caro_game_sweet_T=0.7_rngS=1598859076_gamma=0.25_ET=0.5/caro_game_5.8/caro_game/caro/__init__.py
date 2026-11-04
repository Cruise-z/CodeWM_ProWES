"""Public API for the Caro game.

This module exposes the public interface for the Caro game implementation.
It re-exports essential classes and exceptions to provide a clean API
for users of the caro package.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status

# Define what gets imported with "from caro import *"
__all__ = [
    "Board",
    "CaroGame",
    "Move",
    "Player",
    "Status",
    "InvalidMoveError",
    "GameOverError",
    "has_five_or_more",
]