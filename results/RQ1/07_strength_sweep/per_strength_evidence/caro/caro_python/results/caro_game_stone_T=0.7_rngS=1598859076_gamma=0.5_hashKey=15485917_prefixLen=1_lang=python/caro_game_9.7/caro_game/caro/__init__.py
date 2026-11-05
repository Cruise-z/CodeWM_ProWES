"""Public API for the Caro game.

Exports the core types and entities needed to interact with the game.
"""

from .errors import InvalidMoveError, GameOverError
from .game import CaroGame
from .move import Move
from .types import Player, Status

__all__ = [
    'CaroGame',
    'Player',
    'Status',
    'Move',
    'InvalidMoveError',
    'GameOverError',
]