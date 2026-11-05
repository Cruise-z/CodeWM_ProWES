"""Public API export for the Caro game package.

This module exposes the complete public interface for the Caro game
without causing any side effects upon import.

Exports:
    CaroGame: The main game engine class.
    Player: Enumeration of the two players (X and O).
    Status: Enumeration of all possible game statuses.
    Move: Immutable record type for game moves.
    InvalidMoveError: Exception raised for invalid moves.
    GameOverError: Exception raised when trying to move after game over.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Ensure all exports are explicitly defined to prevent accidental exposure
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]