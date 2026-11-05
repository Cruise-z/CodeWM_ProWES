"""Enumerations for Caro game players and status indicators.

Provides enums for the players (X and O) and game statuses
(IN_PROGRESS, X_WON, O_WON, DRAW) used throughout the Caro game logic.
"""
# Copyright 2023, by Vladimir Kolobovsky.  All rights reserved.


from enum import Enum


class Player(Enum):
    """Enumeration representing the players in the Caro game.

    Each player is represented as an enum value. The enum values
    provide a clear distinction between players X and O.
    """

    X = 'X'
    """ Player 'X' """

    O = 'O'
    """ Player 'O'"""


class Status(Enum):
    """Enumeration representing the status of the Caro game.

    Indicates the current state of the game, whether it's in progress,
    someone has won, or the game has ended in a draw.
    """

    IN_PROGRESS = 'IN_PROGRESS'
    """Game is ongoing"""

    X_WON = 'X_WON'
    """Game has ended with_player X winning"""

    O_WON = 'O_WON'
    """Game has ended with_player O winning"""

    DRAW = 'DRAW'
    """Game has ended in a draw"""