"""Public API for the Caro game implementation.

This module exposes the essential classes and types needed to interact with
the Caro game. It serves as the single point of export for the package,
ensuring clean access to all functionality without side effects.

Exports:
    CaroGame: Main game orchestration class.
    Player: Enumeration representing the two players (X and O).
    Status: Enumeration representing the possible game states.
    Move: Immutable dataclass for tracking game moves.
    InvalidMoveError: Exception raised for invalid moves during gameplay.
    GameOverError: Exception raised when attempting moves on finished games.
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
    "GameOverError",
]