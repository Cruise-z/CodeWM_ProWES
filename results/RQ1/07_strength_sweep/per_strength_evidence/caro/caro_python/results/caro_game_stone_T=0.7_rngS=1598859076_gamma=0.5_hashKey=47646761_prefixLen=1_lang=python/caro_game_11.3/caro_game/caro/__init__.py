"""
Public API for the Caro Game Implementation.

This module exposes the public contract for users of the CaroGame package.
"""

from . import board
from . importerrors
from . import game
from . importmove
from . import rules
from . importtypes

# Import and expose public classes and types
from .board import Board
from .errors import GameOverError, InvalidMoveError
from .game importCaroGame
from .move import.Move
from .rules import has_five_or_more
from . types importPlayer, Status

__all__ = [
    "Board",
    "CaroGame",
    "InvalidMoveError",
    "GameOverError",
    "Move",
    "Player", 
    "Status",
    "hasFiveOrMore",
]