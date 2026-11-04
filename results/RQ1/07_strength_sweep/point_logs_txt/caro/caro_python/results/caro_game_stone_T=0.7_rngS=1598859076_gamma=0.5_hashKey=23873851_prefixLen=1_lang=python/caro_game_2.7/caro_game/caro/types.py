"""Enumeration types for the Caro game.

This module defines the core enumeration types used throughout the Caro game
implementation, including player identifiers and game status states.
"""

from enum import Enum


class Player(Enum):
    """Enumeration representing the two players in a Caro game.

    The players are identified as 'X' and 'O'. These enum values are used
    to represent the active player and the winner of the game.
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