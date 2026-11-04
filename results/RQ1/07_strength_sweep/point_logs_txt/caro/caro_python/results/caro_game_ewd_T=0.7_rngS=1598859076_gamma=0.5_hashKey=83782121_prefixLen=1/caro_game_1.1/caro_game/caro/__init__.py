"""Public API for the Caro game package.

This module exposes the essential classes and exceptions needed to interact
with the Caro game. It serves as the primary interface for users of the package,
providing access to game state, moves, and error handling without executing
any code at import time.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly define what gets exported with "from caro import *"
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]