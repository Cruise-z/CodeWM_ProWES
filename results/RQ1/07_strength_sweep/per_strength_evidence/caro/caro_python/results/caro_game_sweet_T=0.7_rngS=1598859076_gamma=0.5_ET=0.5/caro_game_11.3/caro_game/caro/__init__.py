"""Public API for the Caro game implementation.

This module exposes the core classes and exceptions
that form the public interface of the Caro game.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Importing these symbols makes them available at the package level
# and ensures the API is consistent with the design specification.
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]