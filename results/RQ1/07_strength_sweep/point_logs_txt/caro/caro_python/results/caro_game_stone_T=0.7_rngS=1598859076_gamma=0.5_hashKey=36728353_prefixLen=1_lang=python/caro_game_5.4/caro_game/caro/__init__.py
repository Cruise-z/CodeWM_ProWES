"""Public API for the Caro game.

This module exposes the essential components of the Caro game for external usage.
It provides access to the main game class, enumerations, move records, and errors
without executing any code at import time.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Export all public symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]