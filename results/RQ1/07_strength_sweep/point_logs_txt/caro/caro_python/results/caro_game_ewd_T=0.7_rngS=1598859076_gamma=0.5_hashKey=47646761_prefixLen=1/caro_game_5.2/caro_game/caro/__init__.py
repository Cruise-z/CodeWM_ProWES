"""
Public API surface for the Caro game implementation.

This module exports all necessary classes and types that constitute
the public interface of the Caro game package. It serves as the
central point of access for users of the library, exposing the
CaroGame engine, player enumerations, game status, moves, and
associated exception types.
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