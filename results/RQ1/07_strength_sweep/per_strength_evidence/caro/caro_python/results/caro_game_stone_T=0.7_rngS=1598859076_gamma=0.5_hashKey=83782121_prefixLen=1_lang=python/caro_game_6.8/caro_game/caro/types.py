"""
Enumeration definitions for the Caro game.
These define the logical constants and status indicators.
"""

from enum import Enum


class Player(Enum):
    """Represents the two players in the game."""
    X = 'X'
    O = 'O'


class Status(Enum):
    """Represents the various states a game can be in."""
    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'