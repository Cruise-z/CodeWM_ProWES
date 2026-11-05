"""Public API for the Caro game implementation.

This module exposes the essential types and classes needed to
interact with the Caro game engine. Import this module to
access CaroGame, Player, Status, Move, and error types.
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