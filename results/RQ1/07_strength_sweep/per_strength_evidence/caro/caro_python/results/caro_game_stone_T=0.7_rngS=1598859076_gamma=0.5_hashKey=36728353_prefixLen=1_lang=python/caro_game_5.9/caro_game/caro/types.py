"""Enumeration types for the Caro game.

This module defines the fundamental enum types used throughout the Caro game
logic: Player and Status. These are pure domain entities with no dependencies
on game orchestration or I/O.
"""

from enum import Enum


class Player(Enum):
    """Enumeration representing the two players in a Caro game.

    Players are distinguished by the stones they place on the board.
    """

    X = "X"
    O = "O"


class Status(Enum):
    """Enumeration representing the current state of a Caro game.

    A game transitions through these states as moves are made and wins/draws
    are detected.
    """

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"