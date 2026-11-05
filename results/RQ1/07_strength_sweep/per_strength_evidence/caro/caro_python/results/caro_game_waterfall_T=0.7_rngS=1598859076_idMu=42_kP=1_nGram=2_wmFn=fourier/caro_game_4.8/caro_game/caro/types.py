"""Enumeration types for the Caro game."""

from enum import Enum


class Player(Enum):
    """Represents a player in the Caro game.

    Each player is identified by either 'X' or 'O'.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """Represents the current status of the Caro game.

    The game can be in progress, with X winning, O winning, or drawn.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"