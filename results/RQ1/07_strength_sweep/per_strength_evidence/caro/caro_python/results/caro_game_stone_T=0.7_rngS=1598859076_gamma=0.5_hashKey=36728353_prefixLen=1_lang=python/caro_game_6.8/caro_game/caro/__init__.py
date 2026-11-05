"""Public API for the Caro game package.

Exports all public classes, enums, and exceptions used by the Caro game
implementation. This module should not perform any side effects or
executions at import time.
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