"""Public API for the Caro game implementation."""

# Export the main game engine and supporting types
from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status

# Expose the main classes and enums for convenient access
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
    "Board",
    "has_five_or_more",
]