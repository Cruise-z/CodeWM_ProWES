"""Enumeration types for the Caro game."""

from enum import Enum


class Player(Enum):
    """Represents the players in the Caro game."""

    X = "X"
    O = "O"


class Status(Enum):
    """Represents the status of the Caro game."""

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"