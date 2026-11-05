"""Public API for the Caro game system.

This module exposes the public interface elements of the Caro game,
ensuring a clean and predictable import experience for consumers.

Imports and exports are carefully managed to provide access to
domain entities, game engine, and error types without causing
circular dependencies or exposing internal implementation details.
"""

from ..board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Public API surface
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]