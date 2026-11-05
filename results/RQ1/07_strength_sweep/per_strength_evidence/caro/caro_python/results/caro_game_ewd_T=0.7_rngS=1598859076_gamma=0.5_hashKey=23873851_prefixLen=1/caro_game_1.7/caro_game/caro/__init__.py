"""Public API for the Caro game implementation.

This module exposes the core classes and exceptions needed to interact
with the Caro game logic. It serves as the only entry point for external
consumers of the package, ensuring a clean and stable interface.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Explicitly export symbols to prevent accidental import of internal modules
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]