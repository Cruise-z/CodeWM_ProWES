"""Public API for the Caro game package.

This module provides the public interface for the Caro game, exposing all
necessary classes, enums, and exceptions for external use. It serves as the
single point of import for users of the caro package.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]