"""Public API for the Caro game package.

This module exports all necessary classes and exceptions
to interact with the Caro game engine.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Explicitly export symbols to avoid importing everything with `from caro import *`
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]