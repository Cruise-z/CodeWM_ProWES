"""Public API for the Caro game.

This module provides the public interface for the Caro game engine.
It exposes the core types, errors, and main game class without side effects.
"""

# Import all necessary types and exceptions to expose them as part of the public API
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly define what gets exported when someone imports from caro
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]