"""Public API for the Caro game implementation.

This module exposes the public interface of the Caro game package.
It imports and re-exports the essential classes and types needed
to interact with the game engine.
"""

from .errors import InvalidMoveError, GameOverError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Expose the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]