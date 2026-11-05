"""Public API for the Caro game.

This module exposes the core classes and exceptions that constitute the
public interface of the caro package. It serves as the single point of
import for users of the package.
"""

from .errors import InvalidMoveError, GameOverError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Explicitly export the symbols to prevent accidental import of internals
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError"
]