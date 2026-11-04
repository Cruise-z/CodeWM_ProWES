"""Public API for the Caro game implementation.

This module exposes the essential classes and types needed to interact
with the Caro game engine. It serves as the primary interface for
external code to create games, make moves, and query game state.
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