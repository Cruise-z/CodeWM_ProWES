"""Public API for the Caro game.

This module exposes the core types and classes needed to interact
with the Caro game engine. It serves as the primary interface for
users of the caro package.
"""

# Import and expose the core domain entities
from .errors import GameOverError, InvalidMoveError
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