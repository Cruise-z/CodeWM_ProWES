"""Enumeration types for the Caro game implementation."""

from enum import Enum


class Player(Enum):
    """Enumeration representing the two players in the game."""

    X = "X"
    O = "O"


class Status(Enum):
    """Enumeration representing the game status states."""

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"