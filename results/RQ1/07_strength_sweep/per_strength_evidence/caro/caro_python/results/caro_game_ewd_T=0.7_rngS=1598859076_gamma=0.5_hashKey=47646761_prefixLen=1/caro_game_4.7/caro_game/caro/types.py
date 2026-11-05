"""
Enumeration types for the Caro game implementation.

This module defines the fundamental enumerations used throughout the Caro game,
including Player (X/O) and Status (IN_PROGRESS, X_WON, O_WON, DRAW).

These enumerations are part of the public API and are intended to be imported
and used by external code that interacts with the CaroGame engine, including
test cases.
"""

from enum import Enum


class Player(Enum):
    """
    Enumeration representing the players in a Caro game.

    Each player is represented by an enum value. The values are:
    - X: Represents the first player.
    - O: Represents the second player.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """
    Enumeration representing the possible states of a Caro game.

    Each status represents a phase or outcome of the game:
    - IN_PROGRESS: The game is actively being played.
    - X_WON: Player X has won the game.
    - O_WON: Player O has won the game.
    - DRAW: The game has ended in a draw.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"