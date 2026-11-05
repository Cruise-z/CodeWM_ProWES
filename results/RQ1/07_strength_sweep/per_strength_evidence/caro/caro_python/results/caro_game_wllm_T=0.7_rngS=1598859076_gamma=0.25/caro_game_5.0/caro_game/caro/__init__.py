"""
Public API for the Caro (Five-in-a-row) game implementation.

This module exposes the public interface of the caro package,
ensuring that all necessary classes and exceptions are importable
without any side effects at import time.
"""

from .errors import InvalidMoveError, GameOverError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Expose the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]