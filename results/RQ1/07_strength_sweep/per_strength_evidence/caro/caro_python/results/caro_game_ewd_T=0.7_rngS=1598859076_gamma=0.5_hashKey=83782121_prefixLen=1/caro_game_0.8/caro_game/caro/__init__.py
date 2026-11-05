"""Public API for the Caro game package.

This module exposes the essential classes and types needed to interact with
the Caro game engine. It serves as the primary interface for users of the
caro package, providing access to game state, rules, and move management.

Exports:
    CaroGame: The main game engine class.
    Player: Enumeration representing the two players (X and O).
    Status: Enumeration representing the game states (IN_PROGRESS, X_WON, O_WON, DRAW).
    Move: Immutable record for tracking moves.
    InvalidMoveError: Exception raised for invalid moves during gameplay.
    GameOverError: Exception raised when attempting to move after game end.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Expose all public symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]