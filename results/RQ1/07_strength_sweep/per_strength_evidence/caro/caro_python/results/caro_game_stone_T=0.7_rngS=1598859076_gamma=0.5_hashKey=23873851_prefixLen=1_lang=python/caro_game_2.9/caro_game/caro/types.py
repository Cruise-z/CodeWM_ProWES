"""Enumerations for player and game status.

This module defines the Player and Status enumerations used throughout the Caro game
implementation to represent game state and player identities.
"""

from enum import Enum


class Player(Enum):
    """Enumeration representing the two players in a Caro game.

    The players are identified by their symbols: 'X' and 'O'.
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