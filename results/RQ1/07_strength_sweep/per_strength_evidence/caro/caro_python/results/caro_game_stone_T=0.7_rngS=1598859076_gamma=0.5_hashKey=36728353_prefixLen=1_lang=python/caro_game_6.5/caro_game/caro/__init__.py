"""Public API for the Caro game package.

This module exports the essential components of the Caro game
that constitute its public interface. Importing this module
exposes the types, classes, and errors necessary for game interaction
without executing any code.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Export all public symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]