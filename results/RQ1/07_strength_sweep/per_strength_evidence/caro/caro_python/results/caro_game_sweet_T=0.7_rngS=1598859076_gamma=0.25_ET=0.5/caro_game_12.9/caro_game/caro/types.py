"""Player and game status enumerations for the Caro game."""

from enum import Enum


class Player(Enum):
    """Enumeration of players in the Caro game."""

    X = "X"
    O = "O"


class Status(Enum):
    """Enumeration of possible game states."""

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"