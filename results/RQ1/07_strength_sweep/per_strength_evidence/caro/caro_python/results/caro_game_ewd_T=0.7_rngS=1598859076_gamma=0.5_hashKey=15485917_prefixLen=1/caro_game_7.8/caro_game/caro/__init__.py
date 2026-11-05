"""Public API for the Caro game.

This package exposes the core types, classes, and exceptions
used to interact with the Caro game engine.
"""

# Import all domain entities
from .errors import InvalidMoveError, GameOverError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Explicitly export all symbols to prevent accidental omission
__all__ = [
    'CaroGame',
    'Player',
    'Status', 
    'Move',
    'InvalidMoveError',
    'GameOverError',
]