"""Public API for the Caro game implementation.

This module exposes the core classes and exceptions needed to interact
with the Caro game engine. It serves as the primary interface for
external code to create games, make moves, and query game state.
"""

# Import all necessary components to expose them through this package's public API
from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the main classes and enums at the package level
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]