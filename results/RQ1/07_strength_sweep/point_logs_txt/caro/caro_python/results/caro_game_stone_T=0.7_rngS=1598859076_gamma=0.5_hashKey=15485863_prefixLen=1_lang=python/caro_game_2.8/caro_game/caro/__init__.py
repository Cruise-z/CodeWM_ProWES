"""Public API for the Caro game package.

This module exposes the essential classes and exceptions needed to interact
with the Caro game engine. It serves as the primary interface for users of
the package, providing access to the game logic without any side effects
at import time.
"""

# Import and export the core game components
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
    "GameOverError",
]