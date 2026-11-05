"""Enumeration types for the Caro game domain.

This module contains immutable enumeration classes that define the
possible players (X and O) and game statuses (IN_PROGRESS, X_WON, O_WON, DRAW).

Exports:
    Player: Enumeration of the two players.
    Status: Enumeration of all possible game statuses.
"""

## caro/types.py

from enum import Enum

class Player(Enum):
    """Enumeration representing the players in a game."""
    X = 'X'
    O = 'O'


class Status(Enum):
    """Enumeration representing the status of the game."""
    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'