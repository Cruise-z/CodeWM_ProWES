"""Public API for the Caro game.

This package exposes the core types, exceptions, and main game engine
used to implement and interact with Caro game instances.
"""

# Import the core domain entities
from .errors import InvalidMoveError, GameOverError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Explicitly define what gets exported
__all__ = [
    'CaroGame',
    'Player',
    'Status',
    'Move',
    'InvalidMoveError',
    'GameOverError',
]