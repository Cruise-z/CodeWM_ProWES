"""Public API for the Caro game package.

This module exposes the public interface of the Caro game.
It imports and re-exports essential classes and exceptions
to enable users to interact with the game mechanics safely.
"""

from ._board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Public API surface
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]