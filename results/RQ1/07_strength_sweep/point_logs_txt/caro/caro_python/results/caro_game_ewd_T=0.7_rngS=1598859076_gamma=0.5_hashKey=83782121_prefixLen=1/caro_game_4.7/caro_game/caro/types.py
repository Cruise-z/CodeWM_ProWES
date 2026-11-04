"""
Enumeration definitions for the Caro game implementation.

This module provides the fundamental data types used throughout the Caro game:
Player enumeration (X, O) and Status enumeration (IN_PROGRESS, X_WON, O_WON, DRAW).
"""

from enum import Enum


class Player(Enum):
    """Enumeration representing the two players in the Caro game."""
    X = 'X'
    O = 'O'


class Status(Enum):
    """Enumeration representing the possible states of a Caro game."""
    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'