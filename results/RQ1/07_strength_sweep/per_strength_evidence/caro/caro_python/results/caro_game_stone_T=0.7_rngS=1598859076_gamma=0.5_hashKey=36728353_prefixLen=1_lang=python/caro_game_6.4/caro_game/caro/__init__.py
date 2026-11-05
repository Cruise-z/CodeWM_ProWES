"""Public API for the Caro game package.

Exports all public classes, enums, and exceptions that form the
interface for the Caro game. This module should not execute any
code at import time and must not have side effects.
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