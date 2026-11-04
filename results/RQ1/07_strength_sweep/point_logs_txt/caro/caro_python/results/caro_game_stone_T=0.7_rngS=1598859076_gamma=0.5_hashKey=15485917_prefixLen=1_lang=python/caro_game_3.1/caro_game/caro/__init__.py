"""Public API for the Caro game implementation.

This module provides the public interface for the Caro game,
exposing all necessary types, classes, and exceptions for
game interaction and testing.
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