"""Public API for the Caro game.

This module exposes the core classes and exceptions needed to interact
with the Caro game implementation. It serves as the primary interface
for users of the caro package.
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