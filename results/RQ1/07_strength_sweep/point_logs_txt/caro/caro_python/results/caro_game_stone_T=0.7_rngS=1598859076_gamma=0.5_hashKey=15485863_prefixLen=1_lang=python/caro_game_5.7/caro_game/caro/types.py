"""Enumeration types for the Caro game.

This module defines the core enumerations used throughout the game:
- Player: Represents the two players (X and O)
- Status: Represents the game states (IN_PROGRESS, X_WON, O_WON, DRAW)
"""

from enum import Enum


class Player(Enum):
    """Enum representing the two players in the game."""
    X = 'X'
    O = 'O'


class Status(Enum):
    """Enum representing the different statuses of the game."""
    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'