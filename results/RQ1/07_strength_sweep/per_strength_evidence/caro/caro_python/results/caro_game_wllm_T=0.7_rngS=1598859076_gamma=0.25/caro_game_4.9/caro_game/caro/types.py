"""
Enumeration types for the Caro game.
This module defines the Player and Status enumerations used throughout the game.
"""

from enum import Enum


class Player(Enum):
    """Enumeration representing the two players in the game."""
    X = "X"
    O = "O"


class Status(Enum):
    """Enumeration representing the possible states of the game."""
    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"