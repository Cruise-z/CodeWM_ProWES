"""Enumerations for Caro game player and status.

These enums define the fundamental state and role identifiers
used throughout the Caro game logic.
"""

from enum import Enum


class Player(Enum):
    """Enumeration representing the two players in the Caro game.

    Each player is represented by an enum value.
    """

    X = 'X'
    O = 'O'


class Status(Enum):
    """Enumeration representing the various states of a Caro game.

    A game transitions through these status values as it proceeds.
    """

    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'