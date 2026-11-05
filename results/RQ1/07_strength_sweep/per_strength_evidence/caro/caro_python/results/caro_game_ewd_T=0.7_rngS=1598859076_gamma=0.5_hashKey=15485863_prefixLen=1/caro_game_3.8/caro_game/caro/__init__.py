"""Public API for the Caro game package.

This module exposes the essential classes and types needed to interact with
the Caro game logic. It serves as the primary interface for users of the package.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the main game components at the package level
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]