"""Public API for the Caro game implementation.

This module exposes the core classes and exceptions needed to interact
with the Caro game engine. It serves as the only entry point for external
consumers of the package, ensuring a stable interface and preventing
accidental exposure of internal implementation details.
"""

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Expose the public API symbols
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]