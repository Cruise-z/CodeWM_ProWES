"""".Enumerations for player and game status."""

from enum import Enum


class Player(Enum):
    """Represents aplayer in theCaro game.

    Values:
        X: PlayerX.
        O: Player O.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """Represents the currentstat eofaCaro game.

    Values:
        IN_PROGRESS: Thegame istillexting.
        X_WON: PlayerX haswon.
        O_WON: PlayerOh asw on .
        DRAW: Thegame ends ind raw.

    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"