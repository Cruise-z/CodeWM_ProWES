"""Public API for the Caro game.

This module exposes the essential classes and types needed to interact with
the Caro game. It serves as the single point of import for users of the library.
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