"""Enum types for the Caro game.

This module defines the Player and Status enumerations used throughout the
caro game implementation. These are foundational types that do not depend
on game engine logic or external modules.
"""

from enum import Enum


class Player(Enum):
    """Represents the two players in the Caro game.

    The values are intentionally set to 'X' and 'O' as strings to match
    the traditional notation used in the game. Equality checks will compare
    against these string values correctly.
    """

    X = 'X'
    O = 'O'


class Status(Enum):
    """Represents the current state of the Caro game.

    The status determines the outcome of the game and affects how moves
    can be processed. IN_PROGRESS indicates the game is ongoing, while
    the WIN statuses indicate victory conditions and DRAW indicates a
    tied game.
    """

    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'