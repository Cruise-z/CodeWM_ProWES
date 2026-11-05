"""Public API for the Caro game package.

This module exports the public interface for the Caro game, ensuring that
all essential classes and exceptions are available to consumers of the package.
No side effects occur at import time.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]