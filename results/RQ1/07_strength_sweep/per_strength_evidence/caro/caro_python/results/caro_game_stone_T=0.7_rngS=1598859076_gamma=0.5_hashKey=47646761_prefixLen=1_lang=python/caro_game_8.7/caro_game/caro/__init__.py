"""
Public API for the CaroGame package.

This module exposes the essential components of the CaroGame
implementation to external users and tests. It serves as the
sole入口 for importing essential game elements without executing
side-effects or relying on environmental concerns.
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