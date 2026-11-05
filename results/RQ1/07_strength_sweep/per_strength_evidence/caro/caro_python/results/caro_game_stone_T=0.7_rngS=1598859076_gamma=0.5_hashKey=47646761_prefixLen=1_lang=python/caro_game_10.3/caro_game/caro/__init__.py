"""
Public API for the CaroGame package.

This module exports all essential components that comprise the
public interface for using the CaroGame engine. It ensures that
users can import and use the CaroGame class, enums, and error types
directly from the 'caro' namespace without having to reach into
implementation submodules.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError


# Export symbols for public use
__all__ = [
    'CaroGame',
    'Player', 
    'Status',
    'Move',
    'InvalidMoveError',
    'GameOverError',
]