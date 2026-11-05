"""Enum types for the Caro game.

This module defines the Player and Status enumerations used throughout the
caro game system.
"""

from enum import Enum


class Player(Enum):
    """Represents the two players in the Caro game.

    The values are intentionally set to 'X' and 'O' for clarity and
    compatibility with common representations.
    """

    X = 'X'
    O = 'O'


class Status(Enum):
    """Represents the current状态 of the Caro game.

    The status can be one of the four states:
    - IN_PROGRESS: The game is ongoing.
    - X_WON: Player X has won.
    - O_WON: Player O has won.
    - DRAW: The game ends in a draw.
    """

    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'