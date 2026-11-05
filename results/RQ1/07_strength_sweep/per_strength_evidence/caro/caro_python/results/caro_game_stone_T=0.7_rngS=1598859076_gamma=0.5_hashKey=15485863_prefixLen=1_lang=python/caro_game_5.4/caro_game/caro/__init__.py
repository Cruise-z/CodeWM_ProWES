"""Public API for the Caro game.

This module exposes the core components of the Caro game:
- Game engine (CaroGame)
- Domain types (Player, Status)
- Game events (Move)
- Custom exceptions (InvalidMoveError, GameOverError)
"""

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Explicitly export symbols to prevent accidental import of internals
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError"
]