"""Public API for the Caro game implementation.

This module exposes the essential types and classes needed to interact with
the Caro game. It ensures a consistent interface for game creation, moves,
and state management.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose core symbols for the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]