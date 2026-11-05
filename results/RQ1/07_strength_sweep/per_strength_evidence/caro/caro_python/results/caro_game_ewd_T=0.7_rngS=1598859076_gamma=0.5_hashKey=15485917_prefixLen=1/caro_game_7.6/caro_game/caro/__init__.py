"""Public API for the Caro game.

This package exposes the core types, errors, and main game engine
used to implement and interact with Caro game sessions.
"""

# Import the core domain entities
from .errors import InvalidMoveError, GameOverError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Explicitly define what's exported to prevent accidental imports
__all__ = [
    'CaroGame',
    'Player',
    'Status',
    'Move',
    'InvalidMoveError',
    'GameOverError',
]