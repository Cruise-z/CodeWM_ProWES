"""Public API for the Caro game implementation.

This module exposes the complete public interface for the Caro game,
ensuring that users can import and utilize the essential components
without any unintended side effects or environment coupling.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Export all public symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]