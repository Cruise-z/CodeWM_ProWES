"""Public API for the Caro game.

This module exposes the complete public interface for the Caro game engine,
allowing external code to instantiate games, query state, and handle moves
without direct access to internal implementation details.

Exports:
    - CaroGame: The primary engine class orchestrating the game flow.
    - Player: Enumeration for the two game players (X and O).
    - Status: Enumeration for the game's possible states.
    - Move: Data structure capturing each individual move in the game.
    - InvalidMoveError: Exception raised for illegal moves during gameplay.
    - GameOverError: Exception raised when attempting a move after the game ends.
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