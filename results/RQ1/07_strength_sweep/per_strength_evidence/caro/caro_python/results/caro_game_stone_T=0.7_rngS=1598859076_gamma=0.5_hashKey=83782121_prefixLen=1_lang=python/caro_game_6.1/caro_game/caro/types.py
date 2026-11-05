"""
Enumeration definitions for the Caro game.
These are foundational types that should not import from any orchestration modules.
"""

from enum import Enum


class Player(Enum):
    """Represents a player in the Caro game."""
    X = "X"
    O = "O"


class Status(Enum):
    """Represents the status of a Caro game."""
    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"