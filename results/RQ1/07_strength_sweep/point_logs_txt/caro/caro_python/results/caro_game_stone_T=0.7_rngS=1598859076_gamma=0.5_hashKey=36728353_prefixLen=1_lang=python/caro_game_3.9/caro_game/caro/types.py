"""Enumeration types for the Caro game."""

from enum import Enum


class Player(Enum):
    """Enumeration representing the players in the game.

    Each player is represented by a unique identifier.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """Enumeration representing the status of the game.

    A game can be in progress, or have a winner (X or O),
    or it can be a draw.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"