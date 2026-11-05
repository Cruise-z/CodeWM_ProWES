"""Enumeration types for the Caro game."""
from enum import Enum


class Player(Enum):
    """Represents a player in the Caro game.

    Player(X) represents the cross player, while Player(O) represents
    the nought player.

    Attributes:
        X: The cross player.
        O: The nought player.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """Represents the game status.

    IN_PROGRESS indicates the game is ongoing.
    X_WON and O_WON indicate the respective player won.
    DRAW indicates the game concluded without a winner.

    Attributes:
        IN_PROGRESS: Game in progress.
        X_WON: Cross player won.
        O_WON: Nought player won.
        DRAW: Game concluded as a draw.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"