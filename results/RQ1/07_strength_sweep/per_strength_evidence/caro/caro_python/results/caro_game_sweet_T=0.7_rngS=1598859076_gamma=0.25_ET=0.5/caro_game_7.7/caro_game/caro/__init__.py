"""Public API for the Caro game package.

This module exposes the public interface of the Caro game.
It includes the main game engine, enumerations, move records, and errors.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Import here to make them available at package level
# but without side effects or environmental coupling
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]