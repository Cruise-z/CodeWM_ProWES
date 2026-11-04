"""
Enumeration types for the Caro game implementation.

This module defines the fundamental enumerations used throughout the Caro game,
including Player (X/O) and Status (game states).
"""

from enum import Enum
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from . import game


class Player(Enum):
    """
    Enumeration representing the players in a Caro game.

    Each player is represented by either 'X' or 'O'.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """
    Enumeration representing the possible states of a Caro game.

    A game progresses through several states:
    - IN_PROGRESS: The game is actively being played.
    - X_WON: Player X has won the game.
    - O_WON: Player O has won the game.
    - DRAW: The game has ended in a draw.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"