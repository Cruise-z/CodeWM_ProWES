"""Public API export for the Caro game implementation.

This module exposes the complete public interface of the Caro game
without causing any side effects upon import.
"""

# Re-export essential types and classes to form the public API
from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Ensure that the module can be used as a package without triggering side effects
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]