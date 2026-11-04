"""Public API for the Caro game package.

This module exposes the essential classes and exceptions needed to interact
with the Caro game. It serves as the primary interface for users of the package
and ensures a clean, stable API surface.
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