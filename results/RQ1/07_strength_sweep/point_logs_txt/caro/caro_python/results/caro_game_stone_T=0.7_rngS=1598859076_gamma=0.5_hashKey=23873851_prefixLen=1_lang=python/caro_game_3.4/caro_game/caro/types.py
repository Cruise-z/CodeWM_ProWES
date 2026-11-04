"""Enumerations for player and game status.

This module defines the Player and Status enumerations used throughout the Caro game
implementation to represent game state and player identifiers.
"""

from enum import Enum


class Player(Enum):
    """Enumeration representing the two players in the Caro game.

    The players are identified by the symbols 'X' and 'O'.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """Enumeration representing the possible states of a Caro game.

    The game can be in progress, or it can have a winner (X or O) or be a draw.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"