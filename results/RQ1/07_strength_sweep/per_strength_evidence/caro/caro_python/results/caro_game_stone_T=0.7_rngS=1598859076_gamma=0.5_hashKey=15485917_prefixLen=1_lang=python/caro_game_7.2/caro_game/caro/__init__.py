"""Public API for the Caro game.

This package exposes the core types and classes needed to interact
with the Caro game engine. It ensures a stable interface for
external consumers while keeping internal modules properly isolated.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly export all public symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]