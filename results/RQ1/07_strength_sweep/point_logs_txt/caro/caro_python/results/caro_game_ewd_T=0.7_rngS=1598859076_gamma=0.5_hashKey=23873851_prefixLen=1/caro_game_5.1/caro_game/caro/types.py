"""Enumerations for player constants and game status."""

from enum import Enum


class Player(Enum):
    """Enumeration representing the two players in a Caro game."""

    X = "X"
    O = "O"


class Status(Enum):
    """Enumeration representing the possible statuses of a Caro game."""

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"