"""Enumeration types for the Caro game.

This module defines the core enumeration types used throughout the Caro game
implementation, including player identifiers and game status indicators.
"""

from enum import Enum


class Player(Enum):
    """Enumeration representing the two players in a Caro game.

    The values are intentionally set to 'X' and 'O' to match common
    Caro (Gomoku) notation. The string representations and equality
    comparisons are relied upon by the implementation.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """Enumeration representing the possible states of a Caro game.

    These status values indicate whether the game is currently in progress,
    has been won by one player, or has ended in a draw.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"