"""Public API for the Caro game package.

This module exposes the essential classes and exceptions needed to interact
with the Caro game engine. It serves as the single point of entry for users
of the package, providing access to all public functionality without
introducing side effects or environment dependencies.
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