"""Public API for the Caro game package.

This module exports the essential classes and exceptions needed to interact
with the Caro game engine. It serves as the primary interface for users
of the caro package.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly export the main components of the package
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]