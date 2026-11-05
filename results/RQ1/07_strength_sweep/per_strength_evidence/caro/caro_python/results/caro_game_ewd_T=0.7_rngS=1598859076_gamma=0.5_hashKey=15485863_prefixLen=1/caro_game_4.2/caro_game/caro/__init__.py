"""Public API for the Caro game.

This module exposes the core classes and exceptions needed to interact with
the Caro game logic. It serves as the primary入口 point for users of the
caro package.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly export the public interface
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]