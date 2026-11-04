"""Public API for the Caro game implementation.

This module exposes the essential classes and exceptions needed to interact
with the Caro game. It serves as the primary interface for clients of the
caro package, ensuring a clean separation between the internal implementation
and external usage.

Exports:
    CaroGame: The main game engine class.
    Player: Enumeration representing the two players (X and O).
    Status: Enumeration representing the game states (IN_PROGRESS, X_WON, O_WON, DRAW).
    Move: Data class representing a move made by a player.
    InvalidMoveError: Exception raised for invalid moves during gameplay.
    GameOverError: Exception raised when attempting to move after the game ends.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Explicitly define what gets exported with `from caro import *`
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]