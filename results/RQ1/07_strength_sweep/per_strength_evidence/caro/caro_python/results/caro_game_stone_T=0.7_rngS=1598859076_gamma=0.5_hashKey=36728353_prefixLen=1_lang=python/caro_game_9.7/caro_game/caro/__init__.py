"""Public API for the Caro game domain.

Exports all publicly accessible classes, exceptions, and enums
used by the Caro game implementation. This module should not
execute any logic at import time.
"""

from .errors import (
    InvalidMoveError,
    GameOverError,
)
from .types import (
    Player,
    Status,
)
from .move import Move
from .game import CaroGame

# Ensure all public symbols are explicitly exported
# to maintain a clear and controlled API surface
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]