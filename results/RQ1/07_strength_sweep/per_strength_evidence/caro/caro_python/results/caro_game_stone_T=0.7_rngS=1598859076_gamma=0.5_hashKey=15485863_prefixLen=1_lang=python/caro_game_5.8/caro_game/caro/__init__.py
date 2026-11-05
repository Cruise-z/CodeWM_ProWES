"""Public API for the Caro game.

This package exposes the core classes and types needed to interact with the
Caro game. It provides access to the main game engine, enumerations for players
and game status, move records, and custom exception types.
"""

# Import and expose the core game components
from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Explicitly define what gets imported with "from caro import *"
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError"
]