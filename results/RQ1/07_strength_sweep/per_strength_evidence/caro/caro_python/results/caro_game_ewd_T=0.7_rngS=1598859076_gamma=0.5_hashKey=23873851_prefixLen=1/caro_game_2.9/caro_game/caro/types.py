"""Enumerations for player constants and game status.

This module defines the immutable enumerations used throughout the Caro game
implementation to represent players and game states.
"""

from enum import Enum


class Player(Enum):
    """Enumeration of players in the Caro game."""

    X = "X"
    O = "O"


class Status(Enum):
    """Enumeration of possible game statuses."""

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"