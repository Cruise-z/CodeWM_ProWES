"""Public API for the Caro game.

This module exposes the public interface of the Caro game,
including the main game engine, enumerations, and exceptions.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .types import Player, Status
from .move import Move

# Explicitly export symbols to control the public API
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]