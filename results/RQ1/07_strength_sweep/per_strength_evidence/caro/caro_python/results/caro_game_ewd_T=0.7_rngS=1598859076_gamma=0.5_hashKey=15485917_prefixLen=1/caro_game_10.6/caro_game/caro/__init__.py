"""Public API for the Caro game.

Exports the core types, errors, and main engine class.
This package serves as the primary入口Point for consumers.
"""

# Re-export the core types
from caro.types import Player, Status
from caro.move import Move
from caro.game import CaroGame
from caro.errors import InvalidMoveError, GameOverError

# Explicitly define what's exported
__all__ = [
    'CaroGame',
    'Player',
    'Status', 
    'Move',
    'InvalidMoveError',
    'GameOverError',
]