"""Public API for the Caro game implementation.

This module exposes the core classes and exceptions needed to interact with
the Caro game engine. It serves as the primary interface for users of the
caro package, providing access to the game logic while maintaining
a clean separation of concerns.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly export symbols to make them available at package level
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]