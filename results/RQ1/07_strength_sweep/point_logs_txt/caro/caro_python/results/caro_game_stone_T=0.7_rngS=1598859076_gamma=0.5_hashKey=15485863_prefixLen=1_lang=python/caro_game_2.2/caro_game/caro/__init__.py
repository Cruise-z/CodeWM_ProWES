"""Public API for the Caro game package.

This module exposes the essential classes and exceptions needed to interact
with the Caro game engine. It serves as the single point of import for users
of the package, ensuring a clean and consistent interface.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Expose the public API symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]