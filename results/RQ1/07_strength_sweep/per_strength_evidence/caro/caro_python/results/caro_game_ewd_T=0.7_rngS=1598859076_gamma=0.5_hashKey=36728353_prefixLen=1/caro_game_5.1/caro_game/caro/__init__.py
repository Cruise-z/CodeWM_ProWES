"""Public API export for the Caro game implementation.

This module exposes the complete public interface for the Caro game,
ensuring that users can import and utilize the essential types and classes
without any unintended side effects or internal dependencies.
"""

# Export all public API symbols
# These are the foundational elements of the Caro game
from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Ensure that the module doesn't execute any code at import time
# This keeps the import behavior pure and predictable
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]