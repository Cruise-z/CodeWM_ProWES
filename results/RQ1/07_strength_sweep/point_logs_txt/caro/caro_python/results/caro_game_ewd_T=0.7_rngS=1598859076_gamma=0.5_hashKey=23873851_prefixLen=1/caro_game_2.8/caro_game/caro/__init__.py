"""Public API for the Caro game implementation.

This module exposes the public interface of the Caro game package,
ensuring that all necessary components are available for game usage
without creating any side effects upon import.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly export the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]