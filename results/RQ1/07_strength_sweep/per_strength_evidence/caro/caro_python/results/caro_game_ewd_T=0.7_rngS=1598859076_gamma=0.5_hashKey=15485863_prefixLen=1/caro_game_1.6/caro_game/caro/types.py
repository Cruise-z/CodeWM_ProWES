"""Enumeration types for the Caro game."""

from enum import Enum


class Player(Enum):
    """Represents the two players in the game."""

    X = "X"
    O = "O"


class Status(Enum):
    """Represents the possible states of the game."""

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"