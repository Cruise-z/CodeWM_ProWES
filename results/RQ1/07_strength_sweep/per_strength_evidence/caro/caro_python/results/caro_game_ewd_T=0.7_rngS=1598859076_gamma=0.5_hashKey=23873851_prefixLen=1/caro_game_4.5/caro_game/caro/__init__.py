"""Public API for the Caro game implementation.

This module exposes the essential classes and types needed to interact
with the Caro game. It serves as the single point of export for the
caro package and ensures a clean, consistent interface for users.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the main game components
__all__ = [
    "Board",
    "CaroGame",
    "Move",
    "Player",
    "Status",
    "InvalidMoveError",
    "GameOverError",
]