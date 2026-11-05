"""Public API for the Caro game.

This module exposes the public interface for the Caro game implementation.
It imports and re-exports the essential classes and types needed to interact
with the game engine, without executing any code at import time.

Exported symbols:
- CaroGame: The main game orchestration engine
- Player: Enumeration for game players (X, O)
- Status: Enumeration for game states (IN_PROGRESS, X_WON, O_WON, DRAW)
- Move: Immutable record for tracking game moves
- InvalidMoveError: Exception raised for invalid moves
- GameOverError: Exception raised when attempting moves after game end
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status

__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]