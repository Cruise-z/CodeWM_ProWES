"""Public API for the Caro game package.

Exports all necessary classes, enums, and exceptions for game interaction.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Make sure all public symbols are explicitly exported
# Avoid implicit exports from submodules
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]