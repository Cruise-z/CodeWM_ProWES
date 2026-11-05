"""Public API for the Caro game.

This module exposes the core classes and exceptions that constitute the
public interface of the Caro game implementation. It ensures that only
necessary symbols are available at the package level, avoiding pollution
of the namespace and potential circular import issues.

Exports:
    - CaroGame: The main game engine class.
    - Player: Enumeration for game players (X and O).
    - Status: Enumeration for game states (IN_PROGRESS, X_WON, O_WON, DRAW).
    - Move: Data structure for recording moves.
    - InvalidMoveError: Exception raised for invalid moves.
    - GameOverError: Exception raised when attempting to move after game end.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Expose public API symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]