"""Enumerations for Player and Status in the Caro game.

This module defines the fundamental data types used throughout the Caro game
implementation to represent players and game states.
"""

from enum import Enum


class Player(Enum):
    """Enumeration representing the two players in a Caro game.

    The players are identified by the symbols 'X' and 'O'.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """Enumeration representing the possible states of a Caro game.

    The game can be in progress, or one of the players can have won,
    or the game can have ended in a draw.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"