"""
Public API surface for the Caro game implementation.

This module exports all the public classes, enums, and exceptions
that constitute the Caro game's public interface. It serves as the
only point of import for client code to interact with the library.

It exposes the following entities:
- CaroGame: The main game class for orchestrating gameplay.
- Player: An enumeration for game players ('X' and 'O').
- Status: An enumeration for game statuses (active, win, draw).
- Move: An immutable record for recording game moves.
- InvalidMoveError: Exception raised for invalid moves during gameplay.
- GameOverError: Exception raised for moves attempted after game end.

No side-effects are produced during import.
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