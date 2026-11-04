"""Enumeration types for the Caro game.

This module defines the core enumeration types used throughout the Caro game
implementation, including player identifiers and game status indicators.
"""

from enum import Enum


class Player(Enum):
    """Enumeration representing the two players in a Caro game.

    The values are string representations of the players:
    - X: Represents the first player
    - O: Represents the second player
    """

    X = "X"
    O = "O"


class Status(Enum):
    """Enumeration representing the possible states of a Caro game.

    The values indicate the current condition of the game:
    - IN_PROGRESS: The game is actively being played
    - X_WON: Player X has won the game
    - O_WON: Player O has won the game
    - DRAW: The game has ended in a draw
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"