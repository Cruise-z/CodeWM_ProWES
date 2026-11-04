"""Public API for the Caro game implementation.

This module exposes the essential classes and exceptions needed to interact
with the Caro game engine. It serves as the primary interface for users of
the caro package and ensures a clean, stable API surface.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly export the public API symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]