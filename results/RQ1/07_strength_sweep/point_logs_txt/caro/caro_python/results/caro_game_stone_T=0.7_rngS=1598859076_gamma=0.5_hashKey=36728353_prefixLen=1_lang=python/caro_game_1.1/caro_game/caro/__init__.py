"""Public API for the Caro game.

This module exposes the core types and classes needed to interact with the Caro game.
It serves as the single point of export for the package, ensuring a clean and consistent
interface for users of the library.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the main classes and enums at the package level
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]