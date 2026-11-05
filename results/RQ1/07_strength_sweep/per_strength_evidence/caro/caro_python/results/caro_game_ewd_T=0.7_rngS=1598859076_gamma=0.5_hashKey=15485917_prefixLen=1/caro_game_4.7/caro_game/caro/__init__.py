"""Public API for the Caro game.

This module exposes the core types, exceptions, and game engine
for the Caro game. It serves as the primary interface for
users of the caro package and must not contain any side effects
or environment-dependent code.
"""

# Import and expose the core domain entities
from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Explicitly define what gets exported with `from caro import *`
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]