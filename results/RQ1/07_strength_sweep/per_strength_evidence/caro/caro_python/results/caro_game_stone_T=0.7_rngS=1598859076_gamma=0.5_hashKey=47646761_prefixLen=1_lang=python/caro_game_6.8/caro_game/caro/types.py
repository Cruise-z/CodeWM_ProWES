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
    Enumeration representing the players in the Caro game.

    Each player is identified by a unique value.
    """

    X = "X"
    """
    Represents the first player, typically displayed as 'X'.
    """

    O = "O"
    """
    Represents the second player, typically displayed as 'O'.
    """


class Status(Enum):
    """
    Enumeration representing the possible states of the Caro game.

    These status values define whether the game is in progress,
    has been won by a player, or has ended in a draw.
    """

    IN_PROGRESS = "IN_PROGRESS"
    """
    Indicates the game is still ongoing.
    """

    X_WON = "X_WON"
    """
    Indicates the first player (X) has won the game.
    """

    O_WON = "O_WON"
    """
    Indicates the second player (O) has won the game.
    """

    DRAW = "DRAW"
    """
    Indicates the game has ended in a draw.
    """