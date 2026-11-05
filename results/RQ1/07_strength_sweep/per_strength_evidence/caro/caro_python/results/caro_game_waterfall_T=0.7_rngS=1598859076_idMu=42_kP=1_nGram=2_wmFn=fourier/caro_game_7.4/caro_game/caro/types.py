"""Enumeration types for Caro game."""

from enum import Enum


class Player(Enum):
    """Player enumeration for Caro game.

    Attributes:
        X: Player X
        O: Player O
    """

    X = "X"
    O = "O"


class Status(Enum):
    """Game status enumeration for Caro game.

    Attributes:
        IN_PROGRESS: The game is currently ongoing
        X_WON: Player X has won the game
        O_WON: Player O has won the game
        DRAW: The game ended in a draw
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"