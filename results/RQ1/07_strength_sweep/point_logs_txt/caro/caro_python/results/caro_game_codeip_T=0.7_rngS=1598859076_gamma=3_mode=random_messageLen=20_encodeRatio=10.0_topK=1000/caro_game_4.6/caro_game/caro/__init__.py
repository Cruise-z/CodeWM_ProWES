"""Public API for the Caro game.

This module exposes the complete public interface for the Caro game,
allowing external code to interact with the game without depending on
implementation details.

Exports:
    - CaroGame: The main game engine class.
    - Player: Enumeration for game players (X/O).
    - Status: Enumeration for game states (IN_PROGRESS, X_WON, O_WON, DRAW).
    - Move: Data structure representing a game move.
    - InvalidMoveError: Exception raised for invalid moves.
    - GameOverError: Exception raised when trying to move after game ends.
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