"""Public API for the Caro game package.

This module exposes the public interface of the Caro game, including
the main game engine, enumerations, and exceptions. It serves as the
entry point for importing all necessary components to use the Caro game.
"""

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