"""
Public API for the Caro (Gomoku) game implementation.

This module exports all necessary classes and exceptions that comprise
the public interface of the Caro game package. It serves as the primary
entry point for users of the package and exposes the essential components
needed to create and interact with CaroGame instances.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

__all__ = [
    "CaroGame",
    "Player", 
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError"
]