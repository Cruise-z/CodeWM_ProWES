"""Enumeration types for the Caro game."""

from enum import Enum


class Player(Enum):
    """Represents a player in the Caro game.

    Each player is identified by a unique symbol, either 'X' or 'O'.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """Represents the current status of a Caro game.

    The status indicates whether the game is ongoing, which player has won,
    or if the game has ended in a draw.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"