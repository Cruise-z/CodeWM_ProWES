"""Player and Status enumerations for the Caro game.

These enumerations represent the core state and entities in the game.
"""

from enum import Enum


class Player(Enum):
    """Represents the two players in the Caro game."""

    X = "X"
    O = "O"


class Status(Enum):
    """Represents the possible states of a Caro game."""

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"