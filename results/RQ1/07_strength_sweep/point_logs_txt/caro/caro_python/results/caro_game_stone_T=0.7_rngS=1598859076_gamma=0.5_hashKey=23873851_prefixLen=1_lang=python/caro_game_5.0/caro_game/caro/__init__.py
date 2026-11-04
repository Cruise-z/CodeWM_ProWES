"""Public API for the Caro game implementation.

This module exposes the essential classes and types needed to interact with
the Caro game. It ensures a clean interface without executing code at import
time.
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