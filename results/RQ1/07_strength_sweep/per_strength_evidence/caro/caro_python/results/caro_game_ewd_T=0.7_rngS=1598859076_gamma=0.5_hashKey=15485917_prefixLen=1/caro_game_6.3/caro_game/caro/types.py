"""Enumeration types for the Caro game."""

from enum import Enum


class Player(Enum):
    """Represents a player in the Caro game.

    Each player is represented by either 'X' or 'O'.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """Represents the current status of the Caro game.

    The status can be one of the following:
    - IN_PROGRESS: The game is ongoing.
    - X_WON: Player X has won the game.
    - O_WON: Player O has won the game.
    - DRAW: The game has ended in a draw.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"