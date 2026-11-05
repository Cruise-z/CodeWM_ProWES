"""Public API for the Caro game.

Exports the core types, errors, and main engine class used to interact
with the Caro game system. All imports are kept at the top-level to
maintain clean and predictable access to the package interface.
"""

# Import foundational types
from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Explicitly export all public symbols
__all__ = [
    'CaroGame',
    'Player',
    'Status', 
    'Move',
    'InvalidMoveError',
    'GameOverError',
]