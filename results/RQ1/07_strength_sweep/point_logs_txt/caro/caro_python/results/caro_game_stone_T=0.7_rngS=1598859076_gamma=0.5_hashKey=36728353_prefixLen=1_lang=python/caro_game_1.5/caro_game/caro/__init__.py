"""Public API for the Caro game implementation.

This module exposes the essential classes and exceptions needed to
interact with the Caro game engine. It serves as the single point of
import for users of the library, ensuring a clean and consistent API.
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