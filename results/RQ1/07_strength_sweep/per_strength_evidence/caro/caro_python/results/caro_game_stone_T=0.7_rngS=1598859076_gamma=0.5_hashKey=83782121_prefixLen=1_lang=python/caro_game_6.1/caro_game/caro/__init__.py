"""
Public API for the Caro game package.
This module exports the public interface for the Caro game,
allowing clients to import and use the main classes and exceptions
without side effects or environment coupling.
"""

from .errors import InvalidMoveError, GameOverError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Expose the public API
__all__ = [
    "CaroGame",
    "Player", 
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError"
]