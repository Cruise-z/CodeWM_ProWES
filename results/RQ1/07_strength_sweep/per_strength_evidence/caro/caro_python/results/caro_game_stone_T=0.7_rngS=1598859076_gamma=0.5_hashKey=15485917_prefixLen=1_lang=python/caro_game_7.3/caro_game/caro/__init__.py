"""Public API for the Caro game.

This package exposes the core types and classes required to interact
with the Caro game engine. It ensures that all public-facing symbols
are properly exported without side effects or environmental coupling.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly define what gets exported when doing "from caro import *"
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]