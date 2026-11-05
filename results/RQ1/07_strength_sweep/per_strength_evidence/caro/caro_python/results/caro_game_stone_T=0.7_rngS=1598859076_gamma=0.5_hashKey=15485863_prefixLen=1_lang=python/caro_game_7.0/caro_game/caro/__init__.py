"""Public API for the Caro game implementation.

This module exposes the core classes and types needed to interact with the
Caro game. It serves as the primary入口 point for users of the caro package.
All exports are imported and re-exported here to provide a clean, unified interface.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Explicitly export the symbols to ensure they are available when importing from this package
__all__ = [
    'CaroGame',
    'Player',
    'Status',
    'Move',
    'InvalidMoveError',
    'GameOverError',
]