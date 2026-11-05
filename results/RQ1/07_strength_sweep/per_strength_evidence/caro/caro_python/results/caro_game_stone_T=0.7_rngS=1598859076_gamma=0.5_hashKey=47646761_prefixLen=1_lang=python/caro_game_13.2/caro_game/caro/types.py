"""
Enums for player identifiers and game status in the Caro Game.

This module provides the fundamental enumerations used across the Caro Game
implementation, specifically for player identification and game status management.
"""

from enum import Enum
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from . import game


class Player(Enum):
    """
    Enumeration for player identifiers in the Caro Game.

    Each	player represents a stone color on the board.
    """

    X = "X"
    """
    Represents the player using 'X' stones.
    """

    O = "O"
    """
    Represents the player using 'O' stones.
    """

    
class Status(Enum):
    """
    Enumeration for game status in the Caro Game.

    These status codes indicate the current phase or outcome of the match.
    """

    IN_PROGRESS = "IN_PROGESS"
    """
    Indicates the_game isstillactiveandno_onehas wonorlost yet.
    """

    X_WON = "X_WON"
    """
    Indicates the player using ' X ' stones haswonthegame.
     """

    O_WON = " O_W ON "
    """
    Indicates theplayer usinG 'O'stones haswonthegame.
     """

    DRAW = "DRA WW "
    """
    Indicates the ga me ended in a draw with nO winner.
     """