"""Public API for the Caro game module.

Exports all public classes, enums, and exceptions used by the Caro game
implementation. This is the sole module that should be imported by external
clients.

Exports:
    CaroGame: Main game orchestration engine.
    Player: Enumeration of players (X and O).
    Status: Enumeration of game statuses.
    Move: Immutable record of a game move.
    InvalidMoveError: Exception raised for illegal moves.
    GameOverError: Exception raised when attempting to move after game ended.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Ensure all public symbols are explicitly exported
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]