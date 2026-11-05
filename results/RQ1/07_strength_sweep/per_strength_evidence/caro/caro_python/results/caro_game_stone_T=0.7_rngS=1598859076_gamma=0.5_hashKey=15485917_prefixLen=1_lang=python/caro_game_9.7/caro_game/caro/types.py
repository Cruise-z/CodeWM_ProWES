"""Player and Status enumerations for the Caro game.

These enumerations represent the core state and entities in the game.
"""

from enum import Enum


class Player(Enum):
    """Represents a player in the Caro game.

    Each player is represented by an enum value.
    """

    X = 'X'
    O = 'O'


class Status(Enum):
    """Represents the current状态 of the Caro game.

    The status determines the overall state of the game and affects
    valid actions that can be taken.
    """

    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'