"""Public API for the Caro game package.

This module exports the essential classes and exceptions needed to interact
with the Caro game engine. It serves as the primary interface for users of
the package, providing access to the game logic without exposing internal
implementation details.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Explicitly export the public API symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]