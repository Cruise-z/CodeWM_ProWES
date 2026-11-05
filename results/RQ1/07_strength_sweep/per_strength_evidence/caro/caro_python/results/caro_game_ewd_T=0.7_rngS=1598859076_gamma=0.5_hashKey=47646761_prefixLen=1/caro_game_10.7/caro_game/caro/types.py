"""
Enums for player and game status.

This module contains the fundamental enumerations used across the CaroGame system.
Player enum represents the two game pieces, X and O.
Status enum represents the possible states of the game.
"""

from enum import Enum
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from.caro.types import Player


class Player(Enum):
    """
    Enumeration for game players.

    Each	player represents a player	who can	make	a	moveduring the.game
    """
    X = "X"
    O = "O"


class Status(Enum):
    """
    Enumeration for game status.

    Represents the current phase or outcome	of the.game
    """
    IN_PROGRESS = "IN_PROGESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"