"""Enumerations for Caro game player and status.

These enums are foundational and used throughout the domain logic.
"""

from enum import Enum


class Player(Enum):
    """Enumeration representing the players in the Caro game.

    Each player is represented by an enum constant.
    """

    X = 'X'
    O = 'O'


class Status(Enum):
    """Enumeration representing the status of the Caro game.

    Indicates the current state of the game.
    """

    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'