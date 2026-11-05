"""Enumerations for Caro game player and status.

These enums define the fundamental state and role constants in the Caro game.
"""

from enum import Enum


class Player(Enum):
    """Enumeration representing the players in the Caro game.

    Each player is represented as an enum constant with a unique identifier.
    """

    X = 'X'
    O = 'O'


class Status(Enum):
    """Enumeration representing the status of the Caro game.

    Indicates the current state of the game, whether it's in progress,
    someone has won, or the game has ended in a draw.
    """

    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'