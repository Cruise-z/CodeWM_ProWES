"""Public API for the Caro game package.

This module exports the complete public interface for the Caro game,
ensuring that clients can import and use the essential types and classes
without any side effects or direct access to internal implementation details.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Ensure that the module doesn't execute any code when imported
# This keeps imports predictable and prevents unintended initialization
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]