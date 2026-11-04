"""Enumerated types for the Caro game."""

from enum import Enum


class Player(Enum):
    """Enumeration of players in the Caro game.

    Each player is represented by either 'X' or 'O'.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """Enumeration of game statuses in the Caro game.

    Represents the current state of the game including whether it's in progress,
    won by X, won by O, or ended in a draw.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"