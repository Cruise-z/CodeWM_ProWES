"""
Public API for the CaroGame implementation.

This module exposes the essential components of the CaroGame
domain to external users and test suites. It serves as the
sole interface for importing and using the library's core
functionality without side-effects.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

__all__ = [
    'CaroGame',
    'Player', 
    'Status',
    'Move',
    'InvalidMoveError',
    'GameOverError'
]