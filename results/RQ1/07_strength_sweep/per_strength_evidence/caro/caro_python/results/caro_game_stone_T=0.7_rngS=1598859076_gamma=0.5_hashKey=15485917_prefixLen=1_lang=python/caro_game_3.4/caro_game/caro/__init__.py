"""Public API for the Caro game.

This module exposes the core types and classes needed to interact with
the Caro game engine. It serves as the primary interface for clients
of the caro package.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly define what gets exported when someone does `from caro import *`
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]