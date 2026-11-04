"""Public API for the Caro game package.

This module serves as the primary entry point for the Caro game.
It exports all necessary classes, enums, and exceptions for game interaction.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Import here to avoid circular dependency issues
# These are the public symbols that clients of this package should import from
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]