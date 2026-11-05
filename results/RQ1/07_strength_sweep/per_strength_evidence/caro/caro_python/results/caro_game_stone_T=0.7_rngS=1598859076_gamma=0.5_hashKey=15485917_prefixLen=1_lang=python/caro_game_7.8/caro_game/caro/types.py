"""Player and Status enumerations for the Caro game.

These enumerations represent the core state and entities in the game.
"""

from enum import Enum


class Player(Enum):
    """Represents a player in the Caro game.

    Each player is represented by an enum value, either Player.X or Player.O.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """Represents the current status of a Caro game.

    The status indicates whether the game is in progress, which player has won,
    or if the game resulted in a draw.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"