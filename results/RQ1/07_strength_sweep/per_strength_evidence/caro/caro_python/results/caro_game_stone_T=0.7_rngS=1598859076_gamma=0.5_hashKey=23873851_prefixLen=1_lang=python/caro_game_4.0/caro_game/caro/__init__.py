"""Public API for the Caro game.

This module exposes the essential types, classes, and exceptions needed to interact
with the Caro game implementation. It ensures a clean interface for users of the
caro package without executing any code upon import.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Expose the public API symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]