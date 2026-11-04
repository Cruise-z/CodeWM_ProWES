"""
Public API surface for the Caro game implementation.

This module exports all the public classes, enums, and exceptions that
constitute the Caro game's interface. It serves as the primary entry point
for external code to interact with the Caro game engine.

All imports within this module are purely for re-exporting symbols and
should not introduce side effects or dependencies on runtime-specific modules.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Export public API symbols
__all__ = [
    'CaroGame',
    'Player', 
    'Status',
    'Move',
    'GameOverError',
    'InvalidMoveError'
]