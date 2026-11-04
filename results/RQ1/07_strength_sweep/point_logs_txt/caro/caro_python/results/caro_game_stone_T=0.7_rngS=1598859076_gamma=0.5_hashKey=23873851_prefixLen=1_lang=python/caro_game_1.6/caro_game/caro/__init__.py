"""Public API for the Caro game implementation.

This module exposes the public interface of the Caro game,
allowing users to import and use the core components without
side effects or environment coupling.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]