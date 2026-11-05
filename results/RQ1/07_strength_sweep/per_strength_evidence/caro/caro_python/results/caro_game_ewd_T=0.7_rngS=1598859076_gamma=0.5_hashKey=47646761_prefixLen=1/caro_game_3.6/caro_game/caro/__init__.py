"""Public API for the Caro game implementation.

This module exposes the essential classes and types needed to interact
with the Caro game engine. It serves as the primary interface for
external code to create games, make moves, and query game state.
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
    "GameOverError",
]