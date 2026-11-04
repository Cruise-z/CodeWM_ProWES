"""Public API for the Caro game package.

This module exposes the public interface of the Caro game, ensuring
that all necessary classes and exceptions are available for external use
without causing any side effects at import time.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the main game components
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]