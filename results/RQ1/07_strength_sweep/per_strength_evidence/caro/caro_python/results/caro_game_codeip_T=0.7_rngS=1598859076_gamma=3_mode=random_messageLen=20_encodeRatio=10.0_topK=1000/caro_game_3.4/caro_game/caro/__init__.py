"""Public API for the Caro game implementation.

This module exports all necessary classes, enums, and exceptions
that constitute the public interface of the Caro game package.
"""

from .board import Board
from .errors import InvalidMoveError, GameOverError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose public API symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]