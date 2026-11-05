"""Public API for the Caro game module.

Exports all publicly accessible classes, exceptions, and enums
used by the Caro game implementation.
"""
from .errors importInvalidMoveError, GameOverError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Ensure that the module only exposes what is needed for the API
__all__ = [
    "CaroGame",  "Player",
    "Status",   "Move",
    "InvalidMoveError",   "GameOverError"
]