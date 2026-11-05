"""Enumerations for Caro game player and status.

These enums define the valid values for the current player and game outcome.
"""

from enum import Enum


class Player(Enum):
    """Enumeration representing the players in the Caro game.

    Each player is represented by an enum value. The order of definitions
    determines their string representation and equality behavior.
    """

    X = 'X'
    O = 'O'


class Status(Enum):
    """Enumeration representing the current state of the Caro game.

    Each status indicates a different condition the game may be in.
    """

    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'