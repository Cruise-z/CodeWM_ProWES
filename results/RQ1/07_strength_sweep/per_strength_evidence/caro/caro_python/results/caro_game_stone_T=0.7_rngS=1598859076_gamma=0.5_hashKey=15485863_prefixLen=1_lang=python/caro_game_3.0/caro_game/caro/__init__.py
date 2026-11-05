"""Public API for the Caro game package.

This module exposes the essential classes and exceptions needed to interact
with the Caro game. It serves as the primary interface for users of the package
and ensures that all necessary components are properly imported and exported.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Explicitly export the symbols to make them available at package level
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]