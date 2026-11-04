"""Public API for the Caro game.

This module exposes the core components of the Caro game:
- Game engine (CaroGame)
- Player and Status enumerations
- Move record type
- Error types for game validation
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Expose the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]