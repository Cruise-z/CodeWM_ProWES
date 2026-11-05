"""Public API for the Caro game implementation.

This module exposes the core types and classes needed to interact with
the Caro game. It serves as the primary interface for clients of the
caro package.
"""

# Import and expose the core types
from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Expose the public API symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]