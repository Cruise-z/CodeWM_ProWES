"""Public API exports for the Caro game package.

This module exposes the essential types and classes that form the
public interface of the Caro game. Importing this module should
not trigger any side effects or runtime behavior.
"""

# Re-export essential types and classes from submodules
from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame

# Explicitly define what is exported when someone does `from caro import *`
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]