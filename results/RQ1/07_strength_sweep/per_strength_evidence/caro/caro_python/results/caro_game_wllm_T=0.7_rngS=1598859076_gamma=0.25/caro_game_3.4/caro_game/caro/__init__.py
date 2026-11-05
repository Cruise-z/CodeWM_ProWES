"""Public API for the Caro game.

This module exposes the public interface of the Caro game,
including the main game engine, enumerations, and exceptions.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly export symbols to avoid import star issues
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
    "Board",
]