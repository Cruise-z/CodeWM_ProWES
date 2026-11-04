"""Public API for the Caro game.

This module exposes the core types and classes needed to interact with
the Caro game. It serves as the primary entry point for users of the
caro package and ensures a stable interface for the game engine.
"""

# Import and expose the core game components
from .errors import InvalidMoveError, GameOverError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Explicitly define what gets exported when someone does `from caro import *`
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]