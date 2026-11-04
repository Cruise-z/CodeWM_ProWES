"""Enumerations for Caro game player and status."""

from enum import Enum


class Player(Enum):
    """Enumeration representing the players in the Caro game."""

    X = "X"
    O = "O"


class Status(Enum):
    """Enumeration representing the status of the Caro game."""

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"