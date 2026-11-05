"""Enumerations for Caro game player and status.

These enums define the fundamental state and role identifiers
used throughout the Caro game logic.
"""

from enum import Enum


class Player(Enum):
    """Enumeration representing the players in the Caro game.

    Each player is represented by an enum value, with 'X' and 'O' as the
    standard identifiers. The enum values are intentionally set as
    strings 'X' and 'O' for readability and compatibility.
    """

    X = 'X'
    O = 'O'


class Status(Enum):
    """Enumeration representing the current status of the Caro game.

    This defines all possible game states, indicating either ongoing play,
    a win for one of the players, or a drawn game.
    """

    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'