"""Public API for the Caro game implementation.

This module exposes the essential types and classes needed to interact
with the Caro game engine. The exports are carefully chosen to avoid
side effects and ensure a clean, maintainable interface.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose core game elements publicly
__all__ = [
    "Board",
    "CaroGame",
    "Move",
    "Player",
    "Status",
    "InvalidMoveError",
    "GameOverError",
]