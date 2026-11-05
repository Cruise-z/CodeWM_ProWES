"""Public API for the Caro game package.

Exports all public classes, enums, and exceptions used by the Caro game.
Functions and classes here can be imported by external users of the package.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Ensure all public symbols are explicitly exported
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]