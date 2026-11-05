"""Public API for the Caro game.

This package exposes the core types, errors, and main engine class
used to implement and interact with Caro game sessions. All imports
are purely symbolic; no code execution occurs upon importing.

Exports:
    CaroGame: Main game engine class.
    Player: Enumeration for the two players ('X' and 'O').
    Status: Enumeration for the game status states.
    Move: Record type for tracking individual moves.
    InvalidMoveError: Custom exception for invalid move scenarios.
    GameOverError: Custom exception for attempting moves on concluded games.
"""

# Import all domain-level entities
from .errors import InvalidMoveError, GameOverError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Explicitly export all symbols to make the API clear and predictable
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError"
]