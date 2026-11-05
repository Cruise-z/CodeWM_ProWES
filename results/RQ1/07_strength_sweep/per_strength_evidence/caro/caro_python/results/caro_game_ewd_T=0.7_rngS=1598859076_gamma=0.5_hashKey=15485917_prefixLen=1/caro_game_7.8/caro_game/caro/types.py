"""Player and Status enumerations for the Caro game.

This module defines the core enum types used throughout the game:
- Player: Represents the two players ('X' and 'O')
- Status: Represents the current state of the game
"""

from enum import Enum


class Player(Enum):
    """Enum representing the two players in the game.

    Values:
        X: Player X
        O: Player O
    """

    X = 'X'
    O = 'O'


class Status(Enum):
    """Enum representing the possible states of the game.

    Values:
        IN_PROGRESS: The game is ongoing
        X_WON: Player X has won
        O_WON: Player O has won
        DRAW: The game ended in a draw
    """

    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'