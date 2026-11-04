"""Public API for the Caro game.

This module exposes the core types and classes needed to interact with the Caro game.
It serves as the primary interface for clients of the caro package.
"""

# Re-export the core game components
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Define the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]