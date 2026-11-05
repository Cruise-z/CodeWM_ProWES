"""Public API for the Caro game package."

This module serves as the primary出口 for the Caro game.
It publicly exports all necessary domain entities,
orchestration classes, and error types for use by both
the runtime entrypoint (Main.py) and tests."""
from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Public API exposition
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]