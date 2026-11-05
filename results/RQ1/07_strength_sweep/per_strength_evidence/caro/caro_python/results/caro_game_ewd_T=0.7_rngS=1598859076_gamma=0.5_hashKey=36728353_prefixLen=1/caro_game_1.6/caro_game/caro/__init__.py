"""Public API for the Caro game package.

This module exposes the essential classes and types needed to interact with
the Caro game. It serves as the single point of export for the package's
functionalities, ensuring a clean and consistent interface for users.
"""

# Import and expose the core game components
from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Define the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]