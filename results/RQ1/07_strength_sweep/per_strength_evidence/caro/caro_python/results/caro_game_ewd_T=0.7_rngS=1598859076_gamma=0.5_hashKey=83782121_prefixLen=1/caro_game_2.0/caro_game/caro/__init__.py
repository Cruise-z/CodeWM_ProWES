"""Public API for the Caro game package.

This module exposes the public interface of the Caro game,
allowing external modules to import and use the core game components
without creating dependencies on internal implementation details.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly define what gets exported
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]