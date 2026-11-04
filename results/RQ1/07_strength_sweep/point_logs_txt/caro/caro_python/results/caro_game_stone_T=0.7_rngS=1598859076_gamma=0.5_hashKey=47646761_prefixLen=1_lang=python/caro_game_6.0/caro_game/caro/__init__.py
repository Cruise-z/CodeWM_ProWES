"""
Public API for the Caro game implementation.

This module exposes the public interface for the Caro game, including
the main CaroGame class and supporting types. It serves as the primary
entry point for users of the library.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

__all__ = [
    "CaroGame",
    "Player", 
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError"
]