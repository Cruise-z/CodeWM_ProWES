"""Public API for the Caro game package.

This module exposes the public interface for the Caro game implementation.
It imports and re-exports the essential classes and types needed to interact
with the game engine, without executing any code at import time.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]