"""Public API for the Caro game implementation.

This module exports all public classes, enums, and exceptions that form
the external interface of the Caro game library. It serves as the single
source of truth for what is considered part of the public API.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Export all public symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]