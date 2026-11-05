"""Public API for the Caro game.

This module exposes the public interface of the Caro game, including
the main game engine, enumerations, and error types.

Imports are organized to avoid circular dependencies:
- caro.errors defines foundational exceptions
- caro.types defines Player and Status enums
- caro.move defines the Move data structure
- caro.board defines the Board class
- caro.rules defines pure game rules
- caro.game defines the CaroGame engine
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]