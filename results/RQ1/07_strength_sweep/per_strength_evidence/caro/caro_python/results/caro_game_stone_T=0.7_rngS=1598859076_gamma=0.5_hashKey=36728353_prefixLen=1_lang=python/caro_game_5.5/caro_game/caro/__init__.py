"""Public API for the Caro game package.

This module exports all public classes, enums, and exceptions that form
the external interface of the Caro game. Importing this module should
not trigger any side effects or execute code.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Ensure all public symbols are explicitly exported
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]