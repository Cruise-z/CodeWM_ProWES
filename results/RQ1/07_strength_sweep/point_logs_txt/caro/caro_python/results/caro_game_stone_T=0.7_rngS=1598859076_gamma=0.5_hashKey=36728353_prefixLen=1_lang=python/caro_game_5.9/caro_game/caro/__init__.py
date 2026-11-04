"""Public API for the Caro game implementation.

This module serves as the single point of export for the Caro game
components. It exposes the essential types, classes, and exceptions
needed to interact with the game logic, ensuring a clean and
well-defined interface for consumers of the library.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Export all public symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]