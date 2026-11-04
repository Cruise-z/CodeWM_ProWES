"""Public API for the Caro game implementation.

This module exposes the core classes and exceptions needed to interact
with the Caro game engine. It serves as the primary interface for
external code to create games, make moves, and query game state.
"""

# Import all necessary components to expose them in the public API
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly define what gets exported when someone does "from caro import *"
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]