"""Player and Status enumerations for the Caro game.

These enumerations represent the core state and roles in the game.
"""

from enum import Enum


class Player(Enum):
    """Represents the two players in the Caro game.

    Values:
        X: Player x
        O: Player o
    """

    X = 'X'
    O = 'O'


class Status(Enum):
    """Represents the current状态 of theCaro game.

    Values:
        IN_PROGRESS: Thegame is ongoing.
        X_WON: Player Xin the game.
        O_WON: Player O win the gam.
        DRAW: The gom is a dwa.
    """

    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'