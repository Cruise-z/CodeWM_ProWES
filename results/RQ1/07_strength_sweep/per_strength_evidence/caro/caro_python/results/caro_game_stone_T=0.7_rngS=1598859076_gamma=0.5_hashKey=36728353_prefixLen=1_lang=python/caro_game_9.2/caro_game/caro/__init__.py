"""Public API for the Caro game module.

Exports all publicly accessible classes, exceptions, and enums
used by the Caro game implementation.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Ensure that the module only exposes what is necessary for users
# to interact with the Caro game
__all__ = [
    'CaroGame',
    'Player',
    'Status',
    'Move',
    'InvalidMoveError',
    'GameOverError'
]