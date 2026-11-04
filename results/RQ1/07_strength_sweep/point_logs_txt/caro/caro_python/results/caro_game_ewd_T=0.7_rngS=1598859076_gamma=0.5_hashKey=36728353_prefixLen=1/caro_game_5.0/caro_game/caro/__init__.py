"""Public API export for the Caro game implementation.

This module exposes the complete public interface for the Caro game,
ensuring that users can import and utilize the essential types and classes
without any unintended side effects or internal dependencies.
"""

# Export all public API symbols
# These imports must not cause side effects or environment coupling
from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Ensure that the module namespace contains only the intended public API
# This helps in preventing accidental exposure of internal implementation details
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]