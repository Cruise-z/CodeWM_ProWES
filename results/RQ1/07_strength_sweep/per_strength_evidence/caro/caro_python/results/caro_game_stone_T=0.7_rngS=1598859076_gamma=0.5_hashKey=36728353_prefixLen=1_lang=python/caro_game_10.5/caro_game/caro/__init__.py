"""Public API for the Caro game domain.

Exports all publicly accessible classes, exceptions, and enums
used by clients interacting with the Caro game.
"""
from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Ensure proper import order and avoid import loops
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]