"""Public API for the Caro game package.

This module exposes the essential classes and exceptions needed to interact
with the Caro game engine. It serves as the primary interface for users of
the package and ensures that all necessary components are available without
side effects during import.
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