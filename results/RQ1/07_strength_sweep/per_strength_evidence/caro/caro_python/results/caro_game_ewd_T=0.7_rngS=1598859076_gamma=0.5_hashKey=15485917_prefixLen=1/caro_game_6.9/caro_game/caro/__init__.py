"""Public API for the Caro game.

This package exposes the core types, exceptions, and main game class
used to implement and interact with a Caro game instance.
"""

# Import foundational types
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