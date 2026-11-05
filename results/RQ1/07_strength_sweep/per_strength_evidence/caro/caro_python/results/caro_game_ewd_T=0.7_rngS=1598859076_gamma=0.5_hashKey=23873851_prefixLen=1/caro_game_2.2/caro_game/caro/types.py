"""Enumeration types for the Caro game.

This module defines the core enumeration types used throughout the Caro game
implementation: Player and Status.
"""

from enum import Enum


class Player(Enum):
    """Enumeration representing the two players in the Caro game."""

    X = "X"
    O = "O"


class Status(Enum):
    """Enumeration representing the possible states of a Caro game."""

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"