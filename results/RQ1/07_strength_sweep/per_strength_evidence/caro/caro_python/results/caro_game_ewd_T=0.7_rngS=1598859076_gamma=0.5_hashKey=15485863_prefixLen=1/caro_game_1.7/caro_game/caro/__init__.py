"""Public API for the Caro game package.

This module exposes the essential classes and exceptions needed to interact
with the Caro game. It serves as the primary interface for users of the package.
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