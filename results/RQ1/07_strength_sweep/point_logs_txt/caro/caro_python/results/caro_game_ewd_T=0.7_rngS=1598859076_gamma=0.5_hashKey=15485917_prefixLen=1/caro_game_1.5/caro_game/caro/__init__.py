"""Public API for the Caro game implementation.

This module exposes the core classes and exceptions needed to interact
with the Caro game. It serves as the primary interface for users of the
caro package and ensures a clean, stable API surface.
"""

# Import and expose the core game components
from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Explicitly define what gets imported with "from caro import *"
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]