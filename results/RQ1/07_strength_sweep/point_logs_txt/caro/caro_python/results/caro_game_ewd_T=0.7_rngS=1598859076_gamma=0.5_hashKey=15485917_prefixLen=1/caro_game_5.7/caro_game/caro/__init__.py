"""Public API for the Caro game.

This module serves as the primary入口 for the caro package,
exposing all essential components needed to interact with the game.

Exports:
    CaroGame: The core game engine class.
    Player: Enumeration representing the two players ('X' and 'O').
    Status: Enumeration representing the game status states.
    Move: Data class recording individual moves.
    InvalidMoveError: Exception raised for invalid moves during gameplay.
    GameOverError: Exception raised when trying to move after the game ends.
"""

# Import all public-facing components
from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Explicitly define what gets exported
__all__ = [
    'CaroGame',
    'Player',
    'Status',
    'Move',
    'InvalidMoveError',
    'GameOverError',
]