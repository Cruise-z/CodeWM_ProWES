"""
Enumeration types for the Caro game implementation.

This module defines the fundamental enumerations used throughout the Caro game,
including Player and Status, which represent the state of the game and the players.
"""

from enum import Enum


class Player(Enum):
    """
    Enumeration representing the players in the Caro game.

    Each player is represented by an enum value. The values are:
    - X: Represents the first player
    - O: Represents the second player
    """

    X = "X"
    O = "O"


class Status(Enum):
    """
    Enumeration representing the possible states of the Caro game.

    The game status determines what actions can be taken and what the current
    state of play is. The values are:
    - IN_PROGRESS: The game is actively being played
    - X_WON: Player X has won the game
    - O_WON: Player O has won the game
    - DRAW: The game has ended in a draw
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"