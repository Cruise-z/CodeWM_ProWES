"""Public API for the Caro game package.

This module exposes the core classes and exceptions needed to interact with
the Caro game logic. It serves as the single point of entry for users of the
caro package.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Explicitly export the public interface
__all__ = [
    'CaroGame',
    'Player',
    'Status',
    'Move',
    'InvalidMoveError',
    'GameOverError',
]