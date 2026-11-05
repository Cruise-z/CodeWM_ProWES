"""Enumerations for player and game status."""

from enum import Enum


class Player(Enum):
    """Enumeration of players in the Caro game.

    Each player is represented by either 'X' or 'O'.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """Enumeration of possible game statuses.

    Indicates the current state of the Caro game.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"