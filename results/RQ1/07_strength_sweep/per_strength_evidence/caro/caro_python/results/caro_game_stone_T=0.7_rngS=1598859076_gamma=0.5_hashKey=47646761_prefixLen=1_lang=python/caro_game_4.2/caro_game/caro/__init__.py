"""Public API for the Caro game.

This module exposes the public interface for the Caro game implementation.
It imports and re-exports the essential classes and types needed by users
of the library, ensuring a clean and consistent API surface.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Export only the public API to avoid exposing internal implementation details
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]