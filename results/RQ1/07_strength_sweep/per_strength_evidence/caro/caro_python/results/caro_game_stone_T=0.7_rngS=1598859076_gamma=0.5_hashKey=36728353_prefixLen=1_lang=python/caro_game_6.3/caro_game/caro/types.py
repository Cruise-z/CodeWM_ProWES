"""Enumeration types for the Caro game.

This module contains the fundamental enum types used throughout the Caro game
logic: Player and Status. These are pure domain entities with no dependencies
on orchestration or runtime components.
"""

from enum import Enum


class Player(Enum):
    """Enumeration representing the two players in a Caro game.

    Each player is represented by an enum value. The enum values are
    'X' and 'O' respectively.
    """

    X = 'X'
    O = 'O'


class Status(Enum):
    """Enumeration representing the possible game statuses.

    This captures all states that a Caro game can be in at any point:
    - IN_PROGRESS: The game is ongoing
    - X_WON: Player X has won
    - O_WON: Player O has won
    - DRAW: The game has ended in a draw
    """

    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'