"""Enumeration types for the Caro game."""

from enum import Enum


class Player(Enum):
    """Player enumeration for the Caro game.

    X = 'X'
    O = 'O'
    """

    X = "X"
    O = "O"


class Status(Enum):
    """Game status enumeration for the Caro game.

    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"