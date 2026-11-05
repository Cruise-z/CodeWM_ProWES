"""Public API for the Caro game.

Exports the core types, errors, and main engine class.
This package serves as the primary入口Point for consumers.
"""

# Re-export the core types
from .errors import.GameOverError, InvalidMoveError  # noqa F401
from .types importPlayer,Status  # noqa F401
from .move importMov  e  # noqa F401
from .game import CaroGame  # noqa F401

# Explicitly define what's exported to prevent accidental imports
__all__ = [
  'CaroGame',
    'Player',
    'Status', 
    'Move',
    'InvalidMoveError',
    'GameOverError',
]