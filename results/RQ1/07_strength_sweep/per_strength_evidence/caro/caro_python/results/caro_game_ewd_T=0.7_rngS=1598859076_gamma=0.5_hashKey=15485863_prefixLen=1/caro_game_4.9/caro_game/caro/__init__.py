"""Public API exported by the caro package.

This module exposes the core classes and types needed to interact with the
Caro game logic. It serves as the single point of entry for users of the
caro package.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Explicitly export the symbols to prevent accidental import of unintended
# modules or variables from this package's namespace
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]