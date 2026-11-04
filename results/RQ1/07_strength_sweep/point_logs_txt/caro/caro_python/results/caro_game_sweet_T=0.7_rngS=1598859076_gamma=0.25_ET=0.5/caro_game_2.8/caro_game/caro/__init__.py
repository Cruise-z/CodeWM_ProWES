"""Public API for the Caro game package.

This module exposes the public interface of the Caro game,
including core types, exceptions, and the main game engine.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly export symbols to avoid importing everything with '*'
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]