"""
Enums for player identifiers and game status.

This module provides the fundamental enumerations used across the CaroGame
implementation to define players and game outcomes.
"""

from enum import Enum
from typing import final


@final
class Player(Enum):
    """
    Enumeration for player identifiers.

    Each player is represented as a constant with an underlying
    string value for easy identification and serialization.
    """

    X = "X"
    O = "O"


@final
class Status(Enum):
    """
    Enumeration for game status indicators.

    Represents the current phase or outcome of the CaroGame,
    including ongoing play, win conditions, and draw scenarios.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"