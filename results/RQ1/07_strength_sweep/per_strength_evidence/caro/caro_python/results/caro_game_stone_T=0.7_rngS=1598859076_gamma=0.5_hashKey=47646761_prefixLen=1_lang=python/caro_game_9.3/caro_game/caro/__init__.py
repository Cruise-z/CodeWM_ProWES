"""
Public API for the CaroGame implementation.

This module exports the essential components that comprise the
public interface for using the CaroGame engine. It serves as the
central entry point for clients of the library, exposing the
necessary classes, enums, and exceptions.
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
    "GameOverError",
]