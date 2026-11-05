"""Player and Status enumerations for the Caro game.

This module defines the core enum types used throughout the Caro game
implementation, including Player (X/O) and Status (game states).
"""

from enum import Enum


class Player(Enum):
    """Represents the two players in the Caro game.

    Each player is represented as an enum member with stable identity.
    The string representation is not relied upon for logic correctness.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """Represents the current state of the Caro game.

    The status determines the allowed operations and overall game progression.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"