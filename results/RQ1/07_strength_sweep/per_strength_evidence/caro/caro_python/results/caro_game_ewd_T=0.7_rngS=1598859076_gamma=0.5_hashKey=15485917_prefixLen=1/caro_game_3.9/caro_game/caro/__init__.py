"""Public API for the Caro game.

This module exposes the core types and classes needed to interact with the Caro game.
It serves as the primary入口 point for users of the package, providing access to
the game engine, enumerations, and error types without triggering any side effects
at import time.
"""

# Import all necessary components to expose them in the public API
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly define what gets exported when someone does "from caro import *"
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]