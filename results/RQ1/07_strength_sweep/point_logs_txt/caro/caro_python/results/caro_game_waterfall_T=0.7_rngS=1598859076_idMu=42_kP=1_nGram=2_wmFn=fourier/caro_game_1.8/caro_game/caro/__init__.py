"""Public API for the Caro game.

This module exposes the core types and classes needed to interact with the Caro game.
It serves as the main entry point for users of the package, providing access to:
- The main game engine (CaroGame)
- Game state enumerations (Player, Status)
- Move representation (Move)
- Custom exceptions (InvalidMoveError, GameOverError)

No side effects occur at import time.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly define what gets exported with "from caro import *"
__all__ = [
    "Board",
    "CaroGame",
    "Move",
    "Player",
    "Status",
    "InvalidMoveError",
    "GameOverError",
]