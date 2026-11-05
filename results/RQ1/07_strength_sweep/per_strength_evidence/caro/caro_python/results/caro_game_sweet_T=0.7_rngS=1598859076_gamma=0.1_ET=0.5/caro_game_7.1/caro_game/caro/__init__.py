"""Public API for the Caro game.

This module serves as the primary entry point for the Caro game library.
It exports all necessary classes, enums, and exceptions for use by clients
and tests without any side effects or environmental coupling.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly declare what is exported
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]