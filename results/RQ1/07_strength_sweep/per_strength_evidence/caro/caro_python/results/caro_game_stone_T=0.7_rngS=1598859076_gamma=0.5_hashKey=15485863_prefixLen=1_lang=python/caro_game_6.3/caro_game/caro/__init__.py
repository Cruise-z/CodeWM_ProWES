"""Public API for the Caro game package.

This module exposes the core classes and types needed to interact with the Caro game.
It serves as the single source of truth for external consumers of the package.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Expose all public entities to facilitate easy importing
__all__ = [
    'CaroGame',
    'Player',
    'Status',
    'Move',
    'InvalidMoveError',
    'GameOverError',
]