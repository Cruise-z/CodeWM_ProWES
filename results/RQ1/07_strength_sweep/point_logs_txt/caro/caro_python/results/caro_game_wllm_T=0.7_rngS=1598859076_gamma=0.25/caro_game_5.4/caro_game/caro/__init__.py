"""
Public API surface for the Caro game.
This module exposes the game's public interface, including
classes, enums, and exceptions for use by clients and tests.
"""

from .errors import InvalidMoveError, GameOverError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Re-export the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]