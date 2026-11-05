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

    Each player is represented as a constant with the string values 'X'
    and 'O'. The enum constants are stable and can be reliably compared
    for equality.
    """

    X = "X"
    O = "O"


@final
class Status(Enum):
    """
    Enumeration for game status indicators.

    Represents the current phase or outcome of the CaroGame. The values
    describe whether the game is in_progress, X has Won, O has Won, or
    if the board is Full, leading to a draw.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"