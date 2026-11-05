"""Enumeration types for Caro game."""

from enum import Enum


class Player(Enum):
    """Player enumeration for Caro game.

    Each player is represented by an enum member.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """Game status enumeration for Caro game.

    Represents the current state of the game.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"