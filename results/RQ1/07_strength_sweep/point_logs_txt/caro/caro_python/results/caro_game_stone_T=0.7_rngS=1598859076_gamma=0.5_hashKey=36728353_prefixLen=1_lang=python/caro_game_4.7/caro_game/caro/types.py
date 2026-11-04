"""Enumeration types for the Caro game.

This module defines the fundamental enum types used throughout the Caro game
implementation: Player and Status.
"""

from enum import Enum


class Player(Enum):
    """Enumeration representing the two players in a Caro game.

    Players are denoted as 'X' and 'O'.
    """

    X = 'X'
    O = 'O'


class Status(Enum):
    """Enumeration representing the possible states of a Caro game.

    A game can be in progress, have been won by X, have been won by O,
    or have ended in a draw.
    """

    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'