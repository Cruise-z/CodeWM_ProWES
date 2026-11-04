"""Public API for the Caro game implementation.

This module exposes the public interface of the Caro game package,
ensuring that all necessary components are available for external use
without causing side effects upon import.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Expose all public symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]