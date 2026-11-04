"""Public API for the Caro game package.

This module exposes the essential classes and types needed to interact with
the Caro game implementation. It serves as the primary interface for users
of the package, providing access to the game engine and related enumerations.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]