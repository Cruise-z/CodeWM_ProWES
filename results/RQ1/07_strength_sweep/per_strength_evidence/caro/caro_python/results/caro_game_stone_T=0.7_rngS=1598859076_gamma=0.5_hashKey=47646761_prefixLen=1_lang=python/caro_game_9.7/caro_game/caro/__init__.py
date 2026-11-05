"""
Public API for the CaroGame implementation.

This module exports all essential components that comprise the
public interface for using the CaroGame engine. It serves as the
central entry point for clients of the package, exposing the
necessary classes, enums, and exception types without executing
code upon import.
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