"""Public API for the Caro game implementation.

This module exposes the essential types and classes needed to interact
with the Caro game. It ensures a clean interface for consumers of the
caro package without executing any code upon import.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Expose all public symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]