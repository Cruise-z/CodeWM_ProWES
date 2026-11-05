"""Public API for the Caro game implementation.

This module exposes the essential types and classes needed to interact
with the Caro game engine. The exports are carefully chosen to avoid
side effects at import time and ensure a clean, maintainable interface.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose core game components
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]