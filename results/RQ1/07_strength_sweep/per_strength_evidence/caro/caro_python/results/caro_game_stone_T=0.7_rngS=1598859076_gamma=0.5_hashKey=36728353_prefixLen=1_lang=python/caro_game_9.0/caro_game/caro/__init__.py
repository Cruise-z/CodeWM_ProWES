"""Public API for the Caro game module.

Exports all publicly accessible classes, exceptions, and enums
used by the Caro game implementation.
"""

from .errors import (
    InvalidMoveError,
    GameOverError,
)
from .types import (
    Player,
    Status,
)
from .move import Move
from .game import CaroGame

# Export all public symbols
__all__ = [
    'CaroGame',
    'Player',
    'Status',
    'Move',
    'InvalidMoveError',
    'GameOverError',
]