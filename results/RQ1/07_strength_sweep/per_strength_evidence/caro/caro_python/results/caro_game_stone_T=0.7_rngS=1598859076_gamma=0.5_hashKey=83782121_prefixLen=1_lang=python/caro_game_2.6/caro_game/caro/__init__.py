"""Public API for the Caro game package.

This module exposes the public interface of the Caro game,
allowing clients to import and use the core game components
without any side effects or environmental coupling.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the public API symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]