"""Public API for the Caro game package.

This module exposes the public interface of the Caro game package,
ensuring users have access to all necessary classes, enums, and exceptions
without any side effects at import time.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly export symbols to avoid relying on __all__
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]