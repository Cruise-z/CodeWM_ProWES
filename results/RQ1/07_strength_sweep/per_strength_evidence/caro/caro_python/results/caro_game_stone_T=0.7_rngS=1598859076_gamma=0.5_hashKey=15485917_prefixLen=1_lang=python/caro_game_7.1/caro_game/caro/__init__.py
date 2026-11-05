"""Public API for the Caro game.

This package exposes the core types and classes needed to interact
with the Caro game engine. It ensures a stable interface for
external consumers while keeping internal implementation details hidden.
"""

from .errors import InvalidMoveError, GameOverError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Explicitly export all public symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]