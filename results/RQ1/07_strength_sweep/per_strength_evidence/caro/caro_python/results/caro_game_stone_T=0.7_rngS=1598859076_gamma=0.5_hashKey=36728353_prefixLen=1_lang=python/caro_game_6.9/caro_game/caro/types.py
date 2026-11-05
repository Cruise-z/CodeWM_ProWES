"""Enumeration types for the Caro game.

This module contains the fundamental enum types used throughout the Caro game
logic: Player and Status.
"""

from enum import Enum


class Player(Enum):
    """Enumeration representing the players in the Caro game.

    Each player is represented by an enum value, with 'X' and 'O' as the
    possible values.
    """

    X = 'X'
    O = 'O'


class Status(Enum):
    """Enumeration representing the status of the Caro game.

    Indicates the current state of the game, whether it's in progress,
    someone has won, or the game ended in a draw.
    """

    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'