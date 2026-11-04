"""Public API for the Caro game package.

This module exports the public interface for the Caro game, ensuring
that all necessary classes, enums, and exceptions are available to users
of the package without causing any side effects at import time.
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