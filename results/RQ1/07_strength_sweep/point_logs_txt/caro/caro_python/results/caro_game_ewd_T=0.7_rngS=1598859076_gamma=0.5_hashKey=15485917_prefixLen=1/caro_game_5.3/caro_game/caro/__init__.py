"""Public API for the Caro game.

This module exposes the core types, exceptions, and game engine
for the Caro game. It serves as the primary入口 point for
external consumers and tests.

Exports:
    CaroGame: The core game engine class.
    Player: Enumeration representing the players ('X' or 'O').
    Status: Enumeration representing the game status.
    Move: Data class representing a single move.
    InvalidMoveError: Exception raised for invalid moves.
    GameOverError: Exception raised when trying to move after game ends.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]