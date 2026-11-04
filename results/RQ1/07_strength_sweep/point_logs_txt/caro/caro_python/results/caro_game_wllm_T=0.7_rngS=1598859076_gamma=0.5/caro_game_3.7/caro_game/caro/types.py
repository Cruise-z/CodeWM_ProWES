"""Enumeration types for the Caro game implementation."""

from enum import Enum


class Player(Enum):
    """Represents a player in the Caro game.

    Players are identified by their symbol: 'X' or 'O'.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """Represents the current status of a Caro game.

    The game progresses through these states:
    - IN_PROGRESS: The game is ongoing.
    - X_WON: Player X has won the game.
    - O_WON: Player O has won the game.
    - DRAW: The game has ended in a draw.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"