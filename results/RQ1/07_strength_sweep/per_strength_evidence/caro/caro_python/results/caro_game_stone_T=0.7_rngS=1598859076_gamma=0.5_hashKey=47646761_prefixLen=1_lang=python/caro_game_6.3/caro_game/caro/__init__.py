"""
Public API for the Caro (Gomoku) game implementation.

This module exposes the public interface for the Caro game, including
the main CaroGame class and supporting types. It serves as the primary
入口 for users of the library and defines what is considered part of the
stable public contract.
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