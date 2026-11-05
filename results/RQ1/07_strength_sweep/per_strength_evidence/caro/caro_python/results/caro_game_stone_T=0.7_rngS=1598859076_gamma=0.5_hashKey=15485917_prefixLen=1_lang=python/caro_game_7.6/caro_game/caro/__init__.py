"""Public API for the Caro game.

Exports the core types and entities needed to interact with the game.
This module serves as the primary入口 for consumers of the caro package.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly define what symbols this package makes available
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]