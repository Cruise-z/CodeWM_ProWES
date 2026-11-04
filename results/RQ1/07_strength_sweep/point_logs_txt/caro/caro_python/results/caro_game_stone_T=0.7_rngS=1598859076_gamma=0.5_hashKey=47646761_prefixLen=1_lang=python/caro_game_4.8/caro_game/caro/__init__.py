"""
Public API for the Caro game implementation.

This module exposes the public interface for the Caro game, including
the main CaroGame class and supporting types and exceptions.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]