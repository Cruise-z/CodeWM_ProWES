"""Public API for the Caro game package.

This module exports the essential classes and exceptions needed to interact
with the Caro game engine. It serves as the primary interface for users of
the package, providing access to game state, moves, and error conditions
without executing any code at import time.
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