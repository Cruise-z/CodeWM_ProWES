"""
Enumeration types for the Caro game implementation.

This module defines the fundamental enumerations used throughout the Caro game,
including Player and Status, which represent the state and possible outcomes
of the game.
"""

from enum import Enum


class Player(Enum):
    """
    Enumeration representing the players in the Caro game.

    Each player is represented by an enum value, with 'X' and 'O' being
    the two possible players in the game.
    """
    X = 'X'
    O = 'O'


class Status(Enum):
    """
    Enumeration representing the possible states of the Caro game.

    These status values indicate the current condition of the game,
    whether it's ongoing, or if a player has won or the game is a draw.
    """
    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'