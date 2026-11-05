"""Public API for the Caro game package.

This module exports the essential classes and exceptions needed to interact
with the Caro game engine. It serves as the primary interface for users of
the package and ensures that all necessary components are available without
side effects at import time.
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