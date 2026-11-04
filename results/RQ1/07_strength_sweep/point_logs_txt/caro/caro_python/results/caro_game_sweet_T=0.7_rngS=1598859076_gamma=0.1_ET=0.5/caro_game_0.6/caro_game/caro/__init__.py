"""Public API for the Caro game package.

This module exports all necessary classes and exceptions for using the Caro game.
It ensures that no side effects occur at import time and maintains a clean
interface for client code.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Explicitly export symbols to control the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]