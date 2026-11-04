"""Public API for the Caro game.

This module exposes the core types and classes needed to interact with the Caro game.
It serves as the main entry point for users of the package, providing access to:
- The main game engine (CaroGame)
- Game state enums (Player, Status)
- Move representation (Move)
- Exception types (InvalidMoveError, GameOverError)

No side effects occur at import time.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]