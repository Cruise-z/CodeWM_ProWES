"""
Public API surface for the Caro (Gomoku) game implementation.

This module exposes the public interface of the Caro game package,
making the core classes and types available for import by external code.

It serves as the primary entry point for users of the package,
providing access to the CaroGame engine, player enumerations,
game status types, move records, and error types.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Export only the public API symbols
__all__ = [
    "CaroGame",
    "Player", 
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]