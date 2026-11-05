"""Public API for the Caro game implementation.

This module exposes the core classes and exceptions
that constitute the public interface of the Caro game.
It ensures that consumers of this package can access
the essential components without side effects.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Import here to avoid circular imports
# These are the main components users interacting with the game will need
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]