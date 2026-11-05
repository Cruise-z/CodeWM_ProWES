"""Public API for the Caro game package.

Exports all public classes, enums, and exceptions used to interact with
the Caro game logic. This module should not execute any code at import time.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Export all public symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]