"""
Enumeration types for the Caro game.

This module contains the Player and Status enumerations which
represent the possible states and values in a Caro game.
"""

from enum import Enum


class Player(Enum):
    """
    Enumeration representing the players in a Caro game.

    Each player is represented by an enum value. The values
    'X' and 'O' are chosen for their common association with
    this type of game.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """
    Enumeration representing the status of a Caro game.

    These status codes indicate the current phase or outcome
    of the game.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"