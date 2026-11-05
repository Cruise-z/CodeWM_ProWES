"""
Enumeration types for the Caro game implementation.

This module defines the fundamental enumerations used throughout the Caro game,
including Player (X/O) and Status (IN_PROGRESS, X_WON, O_WON, DRAW).
These enumerations form the core of the game's state and are part of the public API.
"""

from enum import Enum


class Player(Enum):
    """
    Enumeration representing the players in the Caro game.

    Each player is represented by an enum value. The values are strings 'X' and 'O',
    but the primary use is through enum identity for equality checks and pattern matching.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """
    Enumeration representing the possible states of the Caro game.

    These status codes indicate the current condition of the game,
    whether it's in progress, ended in a win for X, ended in a win for O, or ended in a draw.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"