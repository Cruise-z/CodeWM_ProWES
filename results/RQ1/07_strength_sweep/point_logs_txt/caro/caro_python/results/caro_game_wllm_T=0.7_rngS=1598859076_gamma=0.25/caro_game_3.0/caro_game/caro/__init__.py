"""Public API for the Caro game.

This module exposes the public interface of the Caro game package.
It re-exports essential classes and exceptions for use by clients.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly export the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]