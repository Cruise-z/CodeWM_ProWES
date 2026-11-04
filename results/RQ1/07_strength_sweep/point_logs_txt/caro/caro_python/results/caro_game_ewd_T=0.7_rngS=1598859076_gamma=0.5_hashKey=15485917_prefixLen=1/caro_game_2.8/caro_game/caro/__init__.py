"""Public API for the Caro game.

This module exposes the core types and classes needed to interact with
the Caro game. It serves as the primary entry point for users of the
caro package and ensures a stable interface for the game engine.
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