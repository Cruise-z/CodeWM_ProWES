"""Public API for the Caro game package.

Exports all publicly accessible classes, exceptions, and enums
used to interact with the Caro game logic.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Ensure proper import order and avoid import cycles
# by explicitly specifying what is exported
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]