"""Public API for the Caro game implementation.

This module exposes the complete public interface for the Caro game
implementation, allowing clients to construct games, make moves, and query state
without accessing internal module structures directly.

Exports:
    - CaroGame: The primary engine class orchestrating the game logic.
    - Player: Enumeration defining players (X/O).
    - Status: Enumeration defining game states.
    - Move: Data structure representing a game move.
    - InvalidMoveError: Raised for illegal moves during gameplay.
    - GameOverError: Raised for attempts to move after the game ends.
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
    "GameOverError"
]