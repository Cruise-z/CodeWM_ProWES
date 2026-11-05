"""Public API for the Caro game package.

This module exposes the public interface for the Caro game implementation.
It imports and re-exports the essential components needed to use the game,
including game engine, enumerations, move tracking, and error types.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status

__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]