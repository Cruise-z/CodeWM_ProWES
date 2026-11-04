"""Public API exports for the Caro game implementation.

This module exposes the complete public interface for the Caro game,
ensuring that users can import and utilize the essential types, classes,
and exceptions without triggering side effects during import.

Exports:
    CaroGame: Main game engine class.
    Player: Enumeration of players ('X' and 'O').
    Status: Enumeration of game statuses.
    Move: Immutable record of a game move.
    InvalidMoveError: Exception raised for invalid moves.
    GameOverError: Exception raised when attempting to move after game ends.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Ensure all public symbols are explicitly exported
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]