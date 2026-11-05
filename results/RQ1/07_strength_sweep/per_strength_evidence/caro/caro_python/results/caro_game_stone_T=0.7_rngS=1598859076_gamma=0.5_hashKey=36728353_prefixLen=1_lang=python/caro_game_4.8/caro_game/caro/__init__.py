"""Public API for the Caro game implementation.

This module exports the complete public interface of the Caro game,
ensuring that users can import and use the essential components
without any unintended side effects or internal dependencies.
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