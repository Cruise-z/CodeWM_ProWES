"""Public API for the Caro game implementation.

This module exposes the essential types and classes needed to interact
with the Caro game. It ensures a clean interface for users of the library
without causing side effects during import.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Expose all public symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]