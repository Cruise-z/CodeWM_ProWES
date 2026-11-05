"""Public API for the Caro game implementation.

This module exposes the essential types and classes needed to interact
with the Caro game. It ensures a clean interface for consumers of the
caro package without executing code at import time.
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