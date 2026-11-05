"""Public API for the Caro game package.

This module exposes the essential classes and types needed to interact with
the Caro game. It serves as the primary入口 for users of the package,
exporting only those symbols that are intended for external consumption.
No execution occurs at import time.
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Explicitly export the core symbols
__all__ = [
    'CaroGame',
    'Player',
    'Status', 
    'Move',
    'InvalidMoveError',
    'GameOverError',
]