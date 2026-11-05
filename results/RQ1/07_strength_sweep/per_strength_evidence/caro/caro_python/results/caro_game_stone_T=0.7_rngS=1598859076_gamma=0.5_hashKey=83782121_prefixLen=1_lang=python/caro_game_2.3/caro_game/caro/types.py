"""Enumeration types for the Caro game: Player and Status."""

from enum import Enum


class Player(Enum):
    """Enumeration representing the two players in the game."""

    X = "X"
    O = "O"


class Status(Enum):
    """Enumeration representing the possible states of the game."""

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"