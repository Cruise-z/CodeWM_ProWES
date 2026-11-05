"""
Public API for the Caro (Five-in-a-row) game implementation.

This module exposes the public interface of the caro package,
ensuring that all necessary classes and exceptions are available
for users of the library without introducing side effects
or environmental dependencies at import time.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Explicitly export symbols to make them available
# when doing "from caro import *"
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]