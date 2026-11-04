"""Public API for the Caro game package.

This module exports all necessary classes and exceptions
to interact with the Caro game engine.
"""

from .errors import InvalidMoveError, GameOverError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Explicitly export symbols to avoid importing everything with '*'
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]