"""Enumeration types for the Caro game."""

from enum import Enum


class Player(Enum):
    """Player enumeration for the Caro game.

    X represents the first player.
    O represents the second player.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """Game status enumeration for the Caro game.

    IN_PROGRESS indicates the game is ongoing.
    X_WON indicates the first player has won.
    O_WON indicates the second player has won.
    DRAW indicates the game has ended in a draw.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"