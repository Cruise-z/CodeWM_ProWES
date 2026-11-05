"""Public API for the Caro game package.

Exports all public classes, enums, and exceptions used by the Caro game
logic. This module should not perform any operations at import time.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Ensure all public symbols are explicitly exported
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]