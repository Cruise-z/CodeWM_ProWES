"""Public API for the Caro game.

This module exposes the core types and classes needed to interact with the Caro game.
It serves as the main entry point for users of the package, providing access to:
- The main game engine (CaroGame)
- Game state enumerations (Player, Status)
- Move records (Move)
- Custom exceptions (InvalidMoveError, GameOverError)

No execution occurs at import time; this is a pure API export module.
"""

# Import all necessary components to expose them publicly
from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Explicitly define what gets exported when someone does "from caro import *"
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]