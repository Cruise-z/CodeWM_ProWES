"""Public API for the Caro game implementation.

This module exposes the essential classes and exceptions needed to interact
with the Caro game. It serves as the primary interface for clients of the
caro package, ensuring a clean separation between internal implementation
details and external usage.

Exports:
    CaroGame: The main game engine class.
    Player: Enumeration representing the two players (X and O).
    Status: Enumeration representing the game states.
    Move: Data structure for recording moves.
    InvalidMoveError: Exception raised for invalid moves.
    GameOverError: Exception raised when attempting to move after game end.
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