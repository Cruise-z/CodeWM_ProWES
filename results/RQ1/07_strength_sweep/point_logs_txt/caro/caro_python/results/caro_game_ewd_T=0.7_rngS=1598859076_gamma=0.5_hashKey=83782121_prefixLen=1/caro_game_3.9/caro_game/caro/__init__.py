"""Public API for the Caro game package.

This module exports the public interface of the Caro game, ensuring that
all essential components are available for use while maintaining a clean
and predictable API surface.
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