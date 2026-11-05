"""Public API for the Caro game.

This package exposes the core types, errors, and main game class
used to implement and interact with a Caro game.

Exports:
    CaroGame: The primary engine class managing game state and logic.
    Player: Enumeration representing the two players ('X' and 'O').
    Status: Enumeration representing the current game status.
    Move: Immutable data structure tracking individual moves.
    InvalidMoveError: Exception raised for invalid move attempts.
    GameOverError: Exception raised when trying to move past game end.
"""

# Import the core domain entities
from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Explicitly export all symbols to make the API clear and predictable
__all__ = [
    'CaroGame',
    'Player',
    'Status', 
    'Move',
    'InvalidMoveError',
    'GameOverError',
]