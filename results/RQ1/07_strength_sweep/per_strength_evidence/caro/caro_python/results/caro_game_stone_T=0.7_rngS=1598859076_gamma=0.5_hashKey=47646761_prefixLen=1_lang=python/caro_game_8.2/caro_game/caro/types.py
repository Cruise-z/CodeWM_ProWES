"""
Enums for player identifiers and game status.

This module contains the Player and Status enumerations which
are central to representing game state and participant identities.
"""

from enum import Enum


class Player(Enum):
    """
    Enumeration for player identifiers.

    Each player is represented as an enum value. The values
    'X' and 'O' are chosen for their commonality in the Caro (Gomoku) game.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """
    Enumeration for game status indicators.

    Represents the various states a CaroGame instance can be in:
      - IN_PROGRESS: The game is actively taking place
      - X_WON: Player X has formed a winning sequence
      - O_WON: Player O has formed a winning sequence
      - DRAW: The board is filled with no winner
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"