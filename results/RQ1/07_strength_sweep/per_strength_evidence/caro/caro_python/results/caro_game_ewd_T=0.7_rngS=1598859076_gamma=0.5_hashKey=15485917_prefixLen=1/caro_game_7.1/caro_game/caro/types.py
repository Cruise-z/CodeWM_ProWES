"""Enumeration types for the Caro game.

This module defines the core enumeration types used throughout the
Caro game implementation, including Player and Status enumerations.
"""

from enum import Enum


class Player(Enum):
    """Represents the two players in the Caro game.

    The values are intentionally set to 'X' and 'O' as strings to
    match common convention. However, tests and logic should depend
    solely on enum equality, not string representation.
    """

    X = 'X'
    O = 'O'


class Status(Enum):
    """Represents the current状态 of the Caro game.

    The status indicates whether the game is ongoing, which player has won,
    or if the game has ended in a draw.
    """

    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'