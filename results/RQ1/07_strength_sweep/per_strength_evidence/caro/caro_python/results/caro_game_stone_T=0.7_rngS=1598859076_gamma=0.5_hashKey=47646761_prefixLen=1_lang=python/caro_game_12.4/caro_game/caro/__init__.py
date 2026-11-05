"""
Public API for the Caro Game implementation.

This module exposes the public classes and types needed by users
of the CaroGame package. It serves as the primary entry point
for accessing all functionality provided by the package.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types importPlayer, Status

__all__ = [
    "CaroGame",
    "InvalidMoveError",
    "GameOverError",
    "Move",
    "Player", 
    "Status"]