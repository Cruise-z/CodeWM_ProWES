"""Enumerations for Caro game players and status indicators.

Provides strongly-typed enums for game players (X and O) and
 game statuses (IN_PROGRESS, X_WON, O_WON, DRAW).
"""

# Copyright 2023, by Vladimir Kolobovsky.  All rights reserved.

from enum import Enum

class Player(Enum):
    """Enumeration representing the players in a game."""
    X = 'X'
    O = 'O'


class Status(Enum):
    """Enumeration representing the current status of the game."""
    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'