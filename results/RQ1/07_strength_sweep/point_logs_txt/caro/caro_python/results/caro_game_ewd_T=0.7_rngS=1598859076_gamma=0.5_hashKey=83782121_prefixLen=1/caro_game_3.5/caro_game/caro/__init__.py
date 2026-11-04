"""Public API for the Caro game package.

This module exposes the public interface of the Caro game, ensuring that
all essential classes and exceptions are available for import while maintaining
a clean namespace and avoiding side effects at import time.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the main classes and enums at package level
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]