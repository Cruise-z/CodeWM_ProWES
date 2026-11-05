"""Enumeration types for the Caro game.

This module defines the Player and Status enumerations used throughout the
Caro game implementation.
"""

from enum import Enum


class Player(Enum):
    """Represents the two players in the Caro game.

    The values are 'X' and 'O' as strings for clarity and compatibility.
    """

    X = 'X'
    O = 'O'


class Status(Enum):
    """Represents the current status of the Caro game.

    The status can be IN_PROGRESS when the game is ongoing,
    or a win/draw condition when the game has concluded.
    """

    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'