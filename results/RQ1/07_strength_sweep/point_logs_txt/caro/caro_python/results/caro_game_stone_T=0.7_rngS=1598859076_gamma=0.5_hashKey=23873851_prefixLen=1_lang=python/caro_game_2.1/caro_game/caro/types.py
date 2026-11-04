"""Enumeration types for the Caro game.

This module defines the core enumeration types used throughout the Caro game
implementation, including the player identifiers and game status indicators.
"""

from enum import Enum


class Player(Enum):
    """Enumeration representing the two players in a Caro game.

    The players are identified as X and O, corresponding to the traditional
    symbols used in five-in-a-row games.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """Enumeration representing the possible states of a Caro game.

    The game can be in progress, or have a winner (X or O) or be a draw.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"