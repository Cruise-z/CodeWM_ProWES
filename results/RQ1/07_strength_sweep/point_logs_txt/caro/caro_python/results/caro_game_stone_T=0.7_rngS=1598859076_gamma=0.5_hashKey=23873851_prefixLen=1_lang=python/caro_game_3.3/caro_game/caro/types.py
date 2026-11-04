"""Enumerations for player constants and game status.

This module defines the enumerations used throughout the Caro game
implementation to represent players and game states.
"""

from enum import Enum


class Player(Enum):
    """Enumeration representing the two players in a Caro game.

    The players are represented as X and O, which are the standard markers
    in a five-in-a-row game.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """Enumeration representing the possible states of a Caro game.

    The game can be in progress, or one of the players can have won,
    or the game can end in a draw.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"