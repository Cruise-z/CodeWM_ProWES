"""
Public API for the Caro (Gomoku) game implementation.

This module exports the public interface for the Caro game, including
the main game engine, enumerations, and custom exceptions. It serves as
the primary entry point for users of the caro package.
"""

# Import and export game components
from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Export symbols
__all__ = [
    'CaroGame',
    'Player', 
    'Status',
    'Move',
    'InvalidMoveError',
    'GameOverError'
]