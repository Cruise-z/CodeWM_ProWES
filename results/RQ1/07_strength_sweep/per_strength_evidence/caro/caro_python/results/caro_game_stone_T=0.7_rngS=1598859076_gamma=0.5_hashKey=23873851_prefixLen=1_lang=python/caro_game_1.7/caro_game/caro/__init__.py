"""Public API for the Caro game implementation.

This module exposes the public interface of the Caro game,
allowing users to import and use the core components without
side effects or environment coupling.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the public API
__all__ = [
    "Board",
    "CaroGame",
    "Move",
    "Player",
    "Status",
    "InvalidMoveError",
    "GameOverError",
]