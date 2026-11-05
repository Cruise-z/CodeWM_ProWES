"""Public API for the Caro game implementation.

This module exposes the core classes and exceptions needed to interact
with the Caro game engine. It serves as the only entry point for external
consumers of the library, ensuring a clean and stable interface.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the main components of the Caro game API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]