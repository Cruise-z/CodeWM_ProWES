"""Public API for the Caro game.

This module exposes all necessary classes, enums, and exceptions for
interacting with the Caro game system. It serves as the single point of
entry for clients of the package, ensuring a clean and consistent interface.
"""

# Import the foundational types
from .types import Player, Status

# Import the move data structure
from .move import Move

# Import the custom exceptions
from .errors import InvalidMoveError, GameOverError

# Import the main game engine
from .game import CaroGame

# Explicitly define what gets exported when someone does "from caro import *"
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]