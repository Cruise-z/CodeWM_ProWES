"""Enumeration types for the Caro game."""

from enum import Enum


class Player(Enum):
    """Represents a player in the Caro game.

    Each player is identified by an enum member.
    The string representation is used for display purposes.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """Represents the current status of a Caro game.

    The game can be in progress, or one of the players can have won,
    or the game can be a draw.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"