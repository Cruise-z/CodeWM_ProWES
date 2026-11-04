"""Enumeration types for the Caro game: Player and Status."""

from enum import Enum


class Player(Enum):
    """Represents the two players in the Caro game."""

    X = "X"
    O = "O"


class Status(Enum):
    """Represents the possible states of the Caro game."""

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"