"""Enumerations for Caro game player and status.

These enums define the fundamental state and role identifiers
used throughout the Caro game domain.
"""

from enum import Enum
from typing import Any


class Player(Enum):
    """Enumeration representing the players in Caro.

    Each player is represented as an enum value.
    """

    X = 'X'
    O = 'O'


class Status(Enum):
    """Enumeration representing the current status of the Caro game.

    Indicates the overall state of the match, whether it's in progress,
    concluded with a winner, or drawn.
    """

    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'