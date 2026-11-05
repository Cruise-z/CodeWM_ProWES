"""Public API for the Caro game package.

This module exports the essential classes and types needed to interact
with the Caro game. It serves as the primary interface for users of the
caro package and ensures a clean, stable API surface.
"""

from .errors import InvalidMoveError, GameOverError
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