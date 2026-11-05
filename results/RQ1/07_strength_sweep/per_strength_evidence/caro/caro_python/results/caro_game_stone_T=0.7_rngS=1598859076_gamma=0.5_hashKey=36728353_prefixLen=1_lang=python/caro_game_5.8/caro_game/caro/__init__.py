"""Public API for the Caro game package.

This module exports the essential types and classes that form the
public interface for the Caro game. Importing this module should
not trigger any side effects or runtime behavior.

Exports:
    CaroGame: Core game engine class.
    Player: Enumeration for game players.
    Status: Enumeration for game states.
    Move: Data structure for recording moves.
    InvalidMoveError: Exception for invalid moves.
    GameOverError: Exception for attempting moves in completed games.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Ensure all public symbols are explicitly exported
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]