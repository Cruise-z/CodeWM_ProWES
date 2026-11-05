"""Enumeration types for the Caro game.

This module defines the core enumeration types used throughout the
Caro game implementation, including Player and Status.
"""

from enum import Enum


class Player(Enum):
    """Represents the two players in the Caro game.

    The values are intentionally set to 'X' and 'O' to match
    the traditional Caro game symbols.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """Represents the current status of the Caro game.

    The status enum indicates whether the game is ongoing,
    or if a player has won or the game resulted in a draw.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"