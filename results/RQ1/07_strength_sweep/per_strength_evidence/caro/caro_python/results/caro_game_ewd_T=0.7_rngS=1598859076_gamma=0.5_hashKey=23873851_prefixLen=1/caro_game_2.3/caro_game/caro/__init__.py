"""Public API for the Caro game implementation.

This module exposes the public interface of the Caro game package,
including all necessary classes, enumerations, and exceptions.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Export all public symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]