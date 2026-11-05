"""Enumeration types for the Caro game.

This module defines the Player and Status enumerations used throughout the
Caro game implementation.
"""

from enum import Enum


class Player(Enum):
    """Represents the two players in the Caro game.

    The values are intentionally set to 'X' and 'O' for clarity and
    compatibility with common game representations.
    """

    X = 'X'
    O = 'O'


class Status(Enum):
    """Represents the current state of the Caro game.

    The status indicates whether the game is in progress, which player has won,
    or if the game has ended in a draw.
    """

    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'