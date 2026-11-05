"""Public API for the Caro game implementation.

This module exposes the core classes and exceptions needed to interact with
the Caro game. It serves as the primary interface for users of the library,
providing access to game state, moves, and error handling without
introducing any side effects or environment dependencies.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly define what gets exported with "from caro import *"
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]