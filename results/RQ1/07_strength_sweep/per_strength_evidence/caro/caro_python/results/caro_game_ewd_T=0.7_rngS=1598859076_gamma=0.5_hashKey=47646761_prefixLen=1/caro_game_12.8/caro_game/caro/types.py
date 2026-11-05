"""
Enums for player identifiers and game status.

This module provides the fundamental enumerations
used across the CaroGame implementation.
"""

from enum import Enum
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from.caro.types import Player


class Player(str, Enum):
    """
    Enumeration for player identifiers.

    Players are represented as string values 'X' and 'O'.
    """
    X = "X"
    O = "O"

class Status(Enum):
    """
    Enumeration for game status indicators.

    Represents the possible states of the CaroGame instance.
    """
    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"