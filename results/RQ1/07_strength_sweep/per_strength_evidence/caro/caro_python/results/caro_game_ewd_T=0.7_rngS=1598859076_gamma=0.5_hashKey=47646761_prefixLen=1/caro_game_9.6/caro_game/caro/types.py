"""
Enums for player and game status.

These enumerations constitute part of the publicAPI and are exported
by caro/__init__.py. They must be importable without side-effects
and cannot import from orchestration layers like caro.game or entrypoints like Main.
"""

from enum import Enum
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from . import game


class Player(Enum):
    """
    Enumeration representing a player in the CaroGame.

    Each player is identified by either 'X' or 'O'.
    String representation is stable and can be relied upon for equality checks.

    Examples:
        >>> player = Player.X
        >>> player == Player.X
        True
    """

    X = "X"
    O = "O"


class Status(Enum):
    """
    Enumeration representing the current status of the CaroGame.

    A game progresses through the following states:

        - IN_PROGRESS (initial state)
        - X_WON   (player X has won)
        - O_WON   (player O has won)
        - DRAW       (the board has no spaces left and neither player has 5-in-a-row)

    Examples:
        >>> status = Status.IN_PROGRESS
        >>> status == Status.IN_PROGRESS
        True
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"