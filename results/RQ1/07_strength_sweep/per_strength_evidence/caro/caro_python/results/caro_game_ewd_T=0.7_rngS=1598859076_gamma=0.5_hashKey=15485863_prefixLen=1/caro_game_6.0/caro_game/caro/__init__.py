"""Public API exported by the caro package.

This module exposes the core classes and types needed to interact with the
Caro game. It serves as the single source of truth for the package's public
interface and ensures that no side effects occur during imports.
"""

# Import all necessary types and classes from the internal modules
from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Expose the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError"
]