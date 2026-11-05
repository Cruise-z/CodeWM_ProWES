"""Public API for the Caro game package.

This module exposes the essential classes and types needed to interact
with the Caro game implementation. It serves as the single source
of truth for imports related to the core game logic.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Explicitly export the symbols to prevent accidental omission
__all__ = [
    'CaroGame',
    'Player',
    'Status',
    'Move',
    'InvalidMoveError',
    'GameOverError',
]