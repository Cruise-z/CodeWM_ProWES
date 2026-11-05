"""Public API for the Caro game package.

This module exposes the essential classes and types needed to interact with
the Caro game. It serves as the primary入口 for users of the package,
providing access to the core game mechanics without side effects.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Explicitly export symbols to prevent accidental import of internals
__all__ = [
    'CaroGame',
    'Player',
    'Status',
    'Move',
    'InvalidMoveError',
    'GameOverError',
]