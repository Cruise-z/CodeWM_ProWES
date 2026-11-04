"""
Public API surface for the Caro game implementation.

This module exports all necessary classes and types required for
interacting with the Caro game engine. It serves as the primary entry point
for clients of the library, exposing the public interface without side effects.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

__all__ = [
    "CaroGame",
    "Player", 
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]