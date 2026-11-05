"""Player and Status enumerations for the Caro game.

These enumerations represent the core state and roles in the game:
- Player: Represents the two players, 'X' and 'O'
- Status: Represents the current phase/game state
"""

from enum import Enum


class Player(Enum):
    """Represents the two players in the Caro game.

    Each player is represented by their mark:
    - 'X' represents the first player
    - 'O' represents the second player
    """

    X = 'X'
    O = 'O'


class Status(Enum):
    """Represents the current status/state of the Caro game.

    The possible states are:
    - 'IN_PROGRESS': The game is ongoing, and moves can still be played
    - 'X_WON': Player 'X' has won the game
    - 'O_WON': Player 'O' has won the game
    - 'DRAW': The game ends in a draw
    """

    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'