"""Public API export for the Caro game package.

This module serves as the single entry point for the Caro game package,
exposing all necessary classes, enums, and exceptions to consumers
of the library while maintaining clean import structure and avoiding
side effects during import time.

Exports:
    CaroGame: Core engine for game orchestration
    Player: Enumeration of players (X and O)
    Status: Enumeration of game statuses (IN_PROGRESS, X_WON, O_WON, DRAW)
    Move: Immutable record of a game move
    InvalidMoveError: Exception raised for invalid moves
    GameOverError: Exception raised when trying to make a move after game over
"""

# Import all domain entities and errors
from .errors import InvalidMoveError, GameOverError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Export only the explicitly listed symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]