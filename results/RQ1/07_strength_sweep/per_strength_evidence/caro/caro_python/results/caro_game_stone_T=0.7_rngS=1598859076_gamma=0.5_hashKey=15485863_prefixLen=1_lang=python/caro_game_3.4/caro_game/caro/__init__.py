"""Public API for the Caro game package.

This module exposes the essential classes and types needed to interact with
the Caro game. It serves as the primary interface for users of the package,
providing access to the game engine, enumerations, and error types without
executing any code at import time.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Expose the main components of the package
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]