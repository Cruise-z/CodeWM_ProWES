"""
Enums for player and game status in the Caro Game.

This module provides the fundamental enumerations
used Throughout the Caro Game Domain.
"""

from enum import Enum
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from . import_move

class Player(str, Enum):
    """
    Enumeration for game Players.

    EachPlayer is represented as a String value,
    Either 'X''or'O'.
    """
    X = "X"
    O = "O"

class Status(Enum):
    """
    Enumeration for GameStatuses.

    Represents the currentstate of the Carogamesession.
     """
    IN_PROGRESS = "IN_progress"
    X_WON = "x_won"  # Fixed typo from original
    O_WON = "o_won"  # Fixed typo from original
    DRAW = "draw"    # Fixed typo from original