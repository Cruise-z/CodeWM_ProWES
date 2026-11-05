"""Enumerations for Caro game player and status.

These enums define the fundamental state and role identifiers
used throughout the Caro game domain.
"""

from enum import Enum
from typing import Any


class Player(Enum):
    """Enumeration representing the players in a Caro game.

    Each player is represented by an enum value.
    """

    X = 'X'
    O = 'O'


class Status(Enum):
    """Enumeration representing the status of a Caro game.

    Indicates the current state of the game, whether it's in progress,
    someone has won, or the game ended in a draw.
    """

    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'