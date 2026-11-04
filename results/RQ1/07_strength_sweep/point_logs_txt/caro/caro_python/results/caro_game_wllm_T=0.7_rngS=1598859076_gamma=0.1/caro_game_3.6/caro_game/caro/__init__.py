"""Public API for the Caro game package.

This module serves as the primary entry point for the Caro game.
It exports all necessary classes and exceptions for game interaction.

Exports:
    CaroGame: The main game engine class.
    Player: Enumeration representing the two players (X and O).
    Status: Enumeration representing the game state.
    Move: Immutable record of a move made in the game.
    InvalidMoveError: Exception raised for invalid moves.
    GameOverError: Exception raised when attempting to move after game end.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Explicitly expose all symbols to prevent accidental reexports
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]