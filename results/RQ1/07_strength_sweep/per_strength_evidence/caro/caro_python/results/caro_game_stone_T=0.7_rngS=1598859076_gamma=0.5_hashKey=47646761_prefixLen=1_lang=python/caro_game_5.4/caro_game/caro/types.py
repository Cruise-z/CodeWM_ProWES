"""
Enumeration types for the Caro game implementation.

This module contains the Player and Status enumerations which define
the possible states and values in the Caro game.
"""

from enum import Enum


class Player(Enum):
    """
    Enumeration representing the players in the Caro game.

    Each player is represented by an enum value. The values are
    explicitly set to 'X' and 'O' for clarity and consistency.
    """

    X = 'X'
    O = 'O'


class Status(Enum):
    """
    Enumeration representing the status of the Caro game.

    Each status represents a phase or outcome of the game:
    - IN_PROGRESS: The game is actively being played
    - X_WON: Player X has won
    - O_WON: Player O has won
    - DRAW: The game has ended in a draw
    """

    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'