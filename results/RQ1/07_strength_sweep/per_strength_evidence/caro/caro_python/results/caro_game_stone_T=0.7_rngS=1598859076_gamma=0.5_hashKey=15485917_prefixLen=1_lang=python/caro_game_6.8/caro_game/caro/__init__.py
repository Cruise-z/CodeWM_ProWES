"""Public API for the Caro game.

This package exposes the core types and classes needed to interact with
the Caro game engine. It ensures that all public-facing symbols are
importable and properly exported without side effects.
"""

from .errors import InvalidMoveError, GameOverError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Explicitly define what gets exported when someone imports from caro
__all__ = [
    'CaroGame',
    'Player',
    'Status',
    'Move',
    'InvalidMoveError',
    'GameOverError',
]