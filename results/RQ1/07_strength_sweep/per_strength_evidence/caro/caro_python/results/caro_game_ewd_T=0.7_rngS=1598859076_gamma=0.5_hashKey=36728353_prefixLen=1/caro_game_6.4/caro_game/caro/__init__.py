"""Public API export for the Caro game implementation.

This module exposes the complete public interface for the Caro game.
It ensures all necessary components are imported and accessible to
external users of the library while maintaining clean dependency
relationships.
"""

# Re-export essential types and classes to form the public API
from caro.errors import GameOverError, InvalidMoveError
from caro.game import CaroGame
from caro.move import Move
from caro.types import Player, Status

# Ensure that the module doesn't execute any code at import time,
# maintaining the principle of pure import behavior.
__all__ = [
    "CaroGame",
    "Move",
    "Player",
    "Status",
    "InvalidMoveError",
    "GameOverError",
]