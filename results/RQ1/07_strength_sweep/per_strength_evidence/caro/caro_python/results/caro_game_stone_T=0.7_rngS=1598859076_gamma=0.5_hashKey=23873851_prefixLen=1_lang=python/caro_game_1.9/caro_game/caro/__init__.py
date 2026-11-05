"""Public API for the Caro game implementation.

This module exposes the public interface of the Caro game package,
including all essential classes, enumerations, and exceptions needed
to interact with the game logic.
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