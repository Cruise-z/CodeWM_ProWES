"""Public API for the Caro game implementation.

This module exposes the core classes and exceptions needed to interact
with the Caro game system. It serves as the primary interface for
external code to create games, make moves, and query game state.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Import here to avoid circular imports
# The values below are exported to provide a clean public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]