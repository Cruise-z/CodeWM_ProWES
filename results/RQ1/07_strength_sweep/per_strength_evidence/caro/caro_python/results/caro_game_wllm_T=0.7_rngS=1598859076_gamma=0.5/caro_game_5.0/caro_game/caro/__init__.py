"""
Public API surface for the Caro game implementation.

This module exposes all necessary classes and exceptions for
interacting with the Caro game engine. It serves as the primary
entry point for users of the caro package.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Expose the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]