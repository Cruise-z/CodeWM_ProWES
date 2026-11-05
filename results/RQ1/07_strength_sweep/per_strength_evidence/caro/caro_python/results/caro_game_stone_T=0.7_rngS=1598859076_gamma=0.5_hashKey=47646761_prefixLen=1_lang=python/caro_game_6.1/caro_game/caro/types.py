"""
Enumeration types for the Caro game implementation.

This module contains the Player and Status enumerations which define
the possible states and values in the Caro game.
"""

from enum import Enum


class Player(Enum):
    """
    Enumeration representing the players in the Caro game.

    Each player is represented by an enum value, with 'X' representing
    the first player and 'O' representing the second player.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """
    Enumeration representing the possible states of the Caro game.

    These status values indicate the current condition of the game,
    whether it's in progress, has been won by a player, or ended in a draw.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"