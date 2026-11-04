"""Public API for the Caro game implementation.

This module exposes the essential classes and types needed to interact
with the Caro game engine. It serves as the single point of import
for clients using this package.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the main components of the Caro game
__all__ = [
    "Board",
    "CaroGame",
    "Move",
    "Player",
    "Status",
    "InvalidMoveError",
    "GameOverError",
]