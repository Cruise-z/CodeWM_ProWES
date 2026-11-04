"""Public API for the Caro game package.

This module exposes the public interface of the Caro game package,
ensuring that all necessary classes and exceptions are available
for import without side effects.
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