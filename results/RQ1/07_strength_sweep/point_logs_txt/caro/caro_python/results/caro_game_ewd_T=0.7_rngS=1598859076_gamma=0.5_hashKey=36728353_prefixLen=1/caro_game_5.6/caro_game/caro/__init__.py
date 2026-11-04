"""Public API export for the Caro game implementation.

This module serves as the single point of access for the Caro game
components. It exports all necessary classes, types, and errors
that constitute the public interface, ensuring clean dependency
management and preventing accidental exposure of internal modules.
"""

# Export all public symbols
# This ensures that users can import from caro directly without
# needing to reference the underlying module structure.
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# The following ensures the module doesn't execute any code at import time,
# maintaining purity and avoiding side effects during import.

__all__ = [
    "CaroGame",
    "Move",
    "Player",
    "Status",
    "InvalidMoveError",
    "GameOverError",
]