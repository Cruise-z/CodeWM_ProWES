"""Public API for the Caro game implementation.

This module exposes the core classes and exceptions that constitute the
public interface of the Caro game library. It ensures that consumers of
this library have access to all necessary components to interact with
the game state and rules.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Explicitly define what gets exported when someone does `from caro import *`
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]