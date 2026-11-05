"""Public API for the Caro game.

Exports the core types and classes required to interact with the game.
"""

from .errors import InvalidMoveError, GameOverError
from .types import Player, Status
from .move import Move
from .game import CaroGame

__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]