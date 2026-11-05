"""Enumeration types for the Caro game."""

from enum import Enum


class Player(Enum):
    """Represents a player in the Caro game.

    Each player is identified by a unique symbol.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """Represents the current status of a Caro game.

    The status indicates whether the game is in progress, has been won by
    a player, or has ended in a draw.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"