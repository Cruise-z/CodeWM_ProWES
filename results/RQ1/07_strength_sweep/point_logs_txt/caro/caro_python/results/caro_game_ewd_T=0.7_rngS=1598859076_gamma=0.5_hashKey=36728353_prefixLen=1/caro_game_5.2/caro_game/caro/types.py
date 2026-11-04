"""Enumeration types for the Caro game.

This module defines the fundamental enum types used throughout the Caro game
logic: Player and Status.
"""

from enum import Enum


class Player(Enum):
    """Enumeration representing the players in a Caro game.

    Each player is represented by a unique identifier.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """Enumeration representing the status of a Caro game.

    A game can be in progress, or have been won by X, won by O, or drawn.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"