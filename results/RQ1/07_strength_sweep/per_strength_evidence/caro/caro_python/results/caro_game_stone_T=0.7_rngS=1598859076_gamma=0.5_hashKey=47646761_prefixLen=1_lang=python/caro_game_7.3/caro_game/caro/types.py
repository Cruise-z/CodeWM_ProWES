"""
Enumeration types for the Caro game.

This module defines the Player and Status enumerations
used throughout the Caro game implementation.
"""

from enum import Enum
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from . import game


class Player(Enum):
    """
    Enumeration representing players in the Caro game.

    Each player is represented by either 'X' or 'O'.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """
    Enumeration representing the current status of the Caro game.

    A game can be in_progress, X_WON, O_WON, or DRAW.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"