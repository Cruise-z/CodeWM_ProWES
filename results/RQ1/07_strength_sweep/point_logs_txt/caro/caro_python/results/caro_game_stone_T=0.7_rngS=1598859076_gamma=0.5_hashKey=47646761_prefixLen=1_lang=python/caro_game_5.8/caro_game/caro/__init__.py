"""
Public API for the Caro (Gomoku) game implementation.

This module exposes the public interface of the Caro game package,
providing access to the core classes, enums, and exceptions needed
to instantiate and interact with game instances.
"""

# Import and expose the public API components
from .errors import InvalidMoveError, GameOverError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Explicitly define what gets imported with "from caro import *"
__all__ = [
    "CaroGame",
    "Player", 
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError"
]