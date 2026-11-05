"""Public API for the Caro game package.

Exports all public classes, enums, and exceptions that form the
interface for the Caro game. This module should not contain any
executable code beyond imports and exports.
"""

from .errors import GameOverError, InvalidMoveError
from .game import CaroGame
from .move import Move
from .types import Player, Status

# Ensure that the module only exposes what's necessary for the API
# The following symbols are exported for use by clients:
# - CaroGame: Core engine for game logic
# - Player: Enumeration for game players (X/O)
# - Status: Enumeration for game states (IN_PROGRESS, etc.)
# - Move: Immutable record of player actions
# - InvalidMoveError: Exception for illegal moves
# - GameOverError: Exception for moves attempted after game finish

# These are explicitly listed for documentation purposes:
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]