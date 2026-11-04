"""Public API for the Caro game.

This module exposes the public interface of the Caro game, including
the main game engine, enumerations, data structures, and exceptions.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly export symbols to prevent accidental exposure of internal modules
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]