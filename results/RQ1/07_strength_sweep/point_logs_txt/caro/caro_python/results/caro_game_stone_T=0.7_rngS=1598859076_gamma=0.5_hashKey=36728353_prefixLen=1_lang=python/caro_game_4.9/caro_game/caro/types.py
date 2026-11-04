"""Enumeration types for the Caro game.

This module defines the fundamental enum types used throughout the Caro game
implementation: Player and Status.
"""

from enum import Enum


class Player(Enum):
    """Enumeration representing the players in the Caro game.

    Each player is represented by a unique identifier.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """Enumeration representing the possible game statuses.

    Indicates the current state of the Caro game.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"