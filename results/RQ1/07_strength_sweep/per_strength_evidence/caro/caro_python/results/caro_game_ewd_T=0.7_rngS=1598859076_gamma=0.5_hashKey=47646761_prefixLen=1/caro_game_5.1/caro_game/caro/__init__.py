"""
Public API surface for the Caro game implementation.

This module exports the essential components that comprise the public interface
of the Caro game package. It serves as the primary entry point for users of the
library, exposing the core types, classes, and exceptions needed to interact
with the CaroGame engine.

All imports within this module are purely for re-exporting symbols and
should not introduce side effects or dependencies on runtime environments.
"""

from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

__all__ = [
    "CaroGame",
    "Player", 
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError"
]