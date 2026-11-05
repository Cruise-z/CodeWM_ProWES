"""Public API for the Caro game module.

Exports all public classes, enums, and exceptions used to interact with
the Caro game logic. This module should not have side effects
or import from environment-dependent modules like the main entrypoint.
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