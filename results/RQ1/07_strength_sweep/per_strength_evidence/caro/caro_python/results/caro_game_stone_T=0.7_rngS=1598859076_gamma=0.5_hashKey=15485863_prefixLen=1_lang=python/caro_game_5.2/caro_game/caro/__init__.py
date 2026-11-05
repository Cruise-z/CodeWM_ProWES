"""Public API for the Caro game.

This package exposes the core components needed to interact with the Caro game.
It provides access to the main game engine, enumerations, move records, and
error types without causing any side effects upon import.
"""

# Import and expose the main game engine
from .game import CaroGame

# Import and expose enumerations
from .types import Player, Status

# Import and expose move record
from .move import Move

# Import and expose custom exceptions
from .errors import InvalidMoveError, GameOverError

# Explicitly define what gets imported with "from caro import *"
__all__ = [
    'CaroGame',
    'Player',
    'Status',
    'Move',
    'InvalidMoveError',
    'GameOverError',
]