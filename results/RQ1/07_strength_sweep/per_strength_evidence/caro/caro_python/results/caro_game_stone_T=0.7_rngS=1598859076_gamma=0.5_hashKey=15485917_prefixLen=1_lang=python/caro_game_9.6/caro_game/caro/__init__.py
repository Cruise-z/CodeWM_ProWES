"""Public API for the Caro game.

Exports the core types and entities needed to interact with the game.
"""

from .errors import InvalidMoveError, GameOverError
from .game import CaroGame
from .types import Player, Status
from .move import Move

__all__ = [
    'CaroGame',
    'Player',
    'Status',
    'Move',
    'InvalidMoveError',
    'GameOverError',
]