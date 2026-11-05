"""
Public API for the Caro Game Implementation.

This module exposes the essential components of the Caro Game
implementation to external users and tests, adhering to Google style
standards and ensuring a stable public contract.
"""

from . import board
from . importerrors
from . import game
from . importmove
from . import rules
from . import types


# Export public classes and types
# These symbols form the stable public contract
# and must not be removed or altered in a breaking way
CaroGame =game.Game
Player =types.Player
Status =types.Status
Move = move.Move
InvalidMoveError = errors.InvalidMoveError
GameOverError = errors.GameOverError


# Import and expose necessary internal components
# without creating circular imports
__all__ = [
    "CaroGame",
    "Player", 
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]