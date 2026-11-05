"""Public API for the Caro game implementation.

This module exposes the essential classes and types needed to interact
with the Caro game engine. It ensures a clean interface while preventing
side effects during import time.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Expose the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]