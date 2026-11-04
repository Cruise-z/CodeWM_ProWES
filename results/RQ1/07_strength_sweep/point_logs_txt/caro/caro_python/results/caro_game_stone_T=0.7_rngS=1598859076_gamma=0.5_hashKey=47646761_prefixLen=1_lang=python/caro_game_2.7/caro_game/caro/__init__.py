"""Public API for the Caro game implementation.

This module exposes the essential classes and exceptions needed to
interact with the Caro game engine. It serves as the primary entry point
for users of the package, providing access to all core functionality
without causing side effects upon import.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]