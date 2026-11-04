"""Public API for the Caro game.

This module exposes the public interface of the Caro game package.
It imports and re-exports the core components to provide a clean API
for users of the package.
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