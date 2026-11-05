"""Public API for the Caro game module.

Exports all publicly accessible classes, exceptions, and enums
used by clients interacting with the Caro game logic.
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