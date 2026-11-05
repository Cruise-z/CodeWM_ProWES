"""
Enumeration types for the Caro game.

This module contains the Player and Status enumerations which define
the possible states and values in the Caro game.
"""

from enum import Enum


class Player(Enum):
    """
    Enumeration representing the players in the Caro game.

    Each player is represented by an enum value, with 'X' and 'O' as the two
    possible players.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """
    Enumeration representing the status of the Caro game.

    The game status can be one of the following:
      - IN_PROGRESS: The game is still being played.
      - X_WON: Player X has won the game.
      - O_WON: Player O has won the game.
      - DRAW: The game has ended in a draw.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"