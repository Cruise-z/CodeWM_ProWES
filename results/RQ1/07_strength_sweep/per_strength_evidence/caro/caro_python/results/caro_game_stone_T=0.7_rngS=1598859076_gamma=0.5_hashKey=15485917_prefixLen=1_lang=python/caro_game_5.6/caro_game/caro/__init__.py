"""Public API for the Caro game.

This module serves as the entry point for the Caro game library,
exposing all essential classes, enumerations, and exceptions
needed to interact with the game engine.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly define what's exported to prevent accidental imports
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]