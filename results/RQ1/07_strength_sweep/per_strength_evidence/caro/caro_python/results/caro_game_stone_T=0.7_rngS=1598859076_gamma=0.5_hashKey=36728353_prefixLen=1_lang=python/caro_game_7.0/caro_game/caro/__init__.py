"""Public API for the Caro game package.

Exports all public classes, enums, and exceptions used to interact with
the Caro game logic. This module should not execute any code at import time.
"""

from .errors import (
    InvalidMoveError,
    GameOverError,
)
from .types import (
    Player,
    Status,
)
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