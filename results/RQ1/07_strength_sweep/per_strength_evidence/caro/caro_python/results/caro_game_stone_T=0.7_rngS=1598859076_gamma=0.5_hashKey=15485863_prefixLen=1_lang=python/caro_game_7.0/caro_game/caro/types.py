"""Enumeration types for the Caro game.

This module defines the core enumerations used throughout the Caro game implementation.
"""

from enum import Enum


class Player(Enum):
    """Represents the two players in the Caro game.

    The enumeration values are strings 'X' and 'O'.
    """
    X = 'X'
    O = 'O'


class Status(Enum):
    """Represents the different states of the Caro game.

    The game starts in IN_PROGRESS state and transitions to either X_WON, O_WON,
    or DRAW based on win conditions or board fullness.
    """
    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'