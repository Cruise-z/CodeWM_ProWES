"""Public API for the Caro game.

This module exposes the public interface of the Caro game.
It re-exports essential classes and exceptions for use by clients.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status

# Re-export the public API
__all__ = [
    "Board",
    "CaroGame",
    "Move",
    "Player",
    "Status",
    "has_five_or_more",
    "InvalidMoveError",
    "GameOverError",
]