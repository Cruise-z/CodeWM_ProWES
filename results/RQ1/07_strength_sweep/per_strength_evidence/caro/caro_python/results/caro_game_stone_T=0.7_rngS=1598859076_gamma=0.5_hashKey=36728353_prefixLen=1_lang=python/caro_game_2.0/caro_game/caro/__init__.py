"""Public API for the Caro game implementation.

This module exposes the essential classes and exceptions needed to
interact with the Caro game engine. It serves as the single entry point
for consumers of the caro package.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly define what is exported from this package
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]