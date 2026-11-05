"""Public API for the Caro gameimplementation.

This module exposes the public interface elements of the Caro game,
ensuring a clean and predictable import experience for consumers.

No side effects allowed at import time.
"""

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