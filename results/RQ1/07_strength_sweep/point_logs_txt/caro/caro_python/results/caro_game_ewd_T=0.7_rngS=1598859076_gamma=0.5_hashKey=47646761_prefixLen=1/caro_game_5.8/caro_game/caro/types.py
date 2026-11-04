"""
Enumeration types for the Caro game implementation.

This module defines the fundamental enumerations used throughout the Caro game,
including Player (X/O) and Status (IN_PROGRESS, X_WON, O_WON, DRAW).
These enumerations form the core of the game's state and are intended to be
part of the public API.
"""

from enum import Enum
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from . import game


class Player(Enum):
    """
    Enumeration representing the players in the Caro game.

    Each player is represented by an enum value, where:
      - X represents the first player
      - O represents the second player

    These values can be compared directly and are stable identifiers for each player.
    String representations of these enums are defined but tests do not depend
    on the string values beyond basic equality checks.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """
    Enumeration representing the possible states of the Caro game.

    A Caro game progresses through several states during its lifetime,
    starting as IN_PROGRESS and potentially transitioning to one of the
    win or draw outcomes:
      - IN_PROGRESS means that no player has won yet and the board isn't full
      - X_WON signals that player X has formed a winning sequence
      - O_WON signals that player O has formed a winning sequence
      - DRAW indicates that all positions are filled with neither player winning

    These status codes correspond directly to the outcome after each valid move,
    and are part of the public contract for game inspection and decision making.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"