"""
Public API for the Caro (Gomoku) game implementation.

This module exposes the public interface of the Caro game, including
the main game engine, enums, and exception classes. It serves as the
central entry point for users of the library.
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
    "GameOverError",
]