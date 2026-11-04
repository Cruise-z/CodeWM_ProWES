"""Public API for the Caro game package.

This module exposes the essential classes and types needed to interact with
the Caro game. It serves as the primary interface for users of the package,
ensuring that all necessary components are available without side effects.

Exports:
    CaroGame: The main game engine class.
    Player: Enumeration representing the two players (X and O).
    Status: Enumeration representing the game states (IN_PROGRESS, X_WON, O_WON, DRAW).
    Move: Data structure representing a single move in the game.
    InvalidMoveError: Exception raised for invalid moves during gameplay.
    GameOverError: Exception raised when attempting to move after game completion.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Expose all public symbols
__all__ = [
    'CaroGame',
    'Player',
    'Status',
    'Move',
    'InvalidMoveError',
    'GameOverError',
]