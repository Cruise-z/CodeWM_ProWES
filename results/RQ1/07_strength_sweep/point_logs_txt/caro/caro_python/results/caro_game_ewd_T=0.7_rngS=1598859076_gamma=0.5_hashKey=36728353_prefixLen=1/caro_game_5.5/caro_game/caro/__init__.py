"""Public API exports for the Caro game package.

This module exposes the essential components of the Caro game
as the public interface, ensuring clean import patterns and
preventing side effects during import time.
"""

# Re-export core domain entities
from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Ensure all exports are explicitly listed for clarity
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]