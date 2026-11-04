"""Public API for the Caro game package.

This module exposes the core classes and exceptions needed to interact with
the Caro game. It serves as the single source of truth for the package's
public interface, ensuring a clean and consistent API for users of the package.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Explicitly export the symbols to ensure they are available when importing from this package
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError"
]