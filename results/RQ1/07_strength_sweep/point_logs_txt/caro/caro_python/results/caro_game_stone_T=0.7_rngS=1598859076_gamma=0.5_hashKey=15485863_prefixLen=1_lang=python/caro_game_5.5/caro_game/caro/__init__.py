"""Public API for the Caro game.

This package exposes the core classes and enumerations needed to interact
with the Caro game system. It provides access to the main game engine,
player and status enumerations, move records, and custom exceptions.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Expose all public symbols
__all__ = [
    'CaroGame',
    'Player',
    'Status',
    'Move',
    'InvalidMoveError',
    'GameOverError',
]