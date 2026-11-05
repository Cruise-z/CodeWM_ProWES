"""Public API for the Caro game.

This module exposes the core types, exceptions, and game engine
for the Caro game. It serves as the primary入口 point for
external users of the package.
"""

# Import all necessary types and exceptions
from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Explicitly export the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]