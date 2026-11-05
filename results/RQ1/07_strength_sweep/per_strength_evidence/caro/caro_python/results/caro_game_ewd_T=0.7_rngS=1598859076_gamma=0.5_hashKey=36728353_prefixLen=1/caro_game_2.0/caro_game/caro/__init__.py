"""Public API for the Caro game implementation.

This module exposes the essential classes and types needed to interact with
the Caro game. It serves as the primary interface for users of the library,
providing access to game state, moves, and error handling mechanisms.
"""

# Import and expose the core game components
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Define the public API surface
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]