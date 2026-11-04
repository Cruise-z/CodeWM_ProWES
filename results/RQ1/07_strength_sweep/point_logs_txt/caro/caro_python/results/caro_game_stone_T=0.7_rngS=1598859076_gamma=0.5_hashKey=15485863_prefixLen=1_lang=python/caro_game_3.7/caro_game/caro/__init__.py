"""Public API for the Caro game.

This module exposes the core classes and exceptions needed to interact with
the Caro game logic. It serves as the primary interface for users of the caro
package, providing access to the game engine, player enumeration, game status,
move records, and custom exceptions.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Expose the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]