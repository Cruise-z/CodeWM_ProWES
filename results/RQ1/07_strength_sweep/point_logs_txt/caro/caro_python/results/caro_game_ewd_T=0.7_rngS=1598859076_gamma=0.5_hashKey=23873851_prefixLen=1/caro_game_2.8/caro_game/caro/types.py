"""Enumerations for player and game status.

This module defines the Player and Status enumerations used throughout the Caro game
implementation to represent the active player and current game state.
"""

from enum import Enum


class Player(Enum):
    """Enumeration representing the two players in a Caro game."""

    X = "X"
    O = "O"


class Status(Enum):
    """Enumeration representing the possible states of a Caro game."""

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"