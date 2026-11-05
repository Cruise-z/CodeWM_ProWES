"""Enumeration types for the Caro game.

This module defines the core enumeration types used throughout the Caro game
implementation, including player identifiers and game status states.
"""

from enum import Enum


class Player(Enum):
    """Enumeration representing the two players in a Caro game.

    The values are intentionally set to 'X' and 'O' to match common
    Caro (Gomoku) notation. The string representations and equality
    comparisons are relied upon by the implementation.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """Enumeration representing the possible states of a Caro game.

    These statuses correspond to different phases of gameplay:
    - IN_PROGRESS: The game is actively being played
    - X_WON: Player X has won the game
    - O_WON: Player O has won the game
    - DRAW: The game has ended in a draw (board is full with no winner)
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"