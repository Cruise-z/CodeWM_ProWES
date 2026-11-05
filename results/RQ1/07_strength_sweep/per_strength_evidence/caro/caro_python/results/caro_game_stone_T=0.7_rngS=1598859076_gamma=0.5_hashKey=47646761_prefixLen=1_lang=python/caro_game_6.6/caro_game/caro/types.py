"""
Enumeration types for the Caro game implementation.

This module contains the Player and Status enumerations which define
the possible states and values in the Caro game.
"""

from enum import Enum


class Player(Enum):
    """
    Enumeration representing the players in the Caro game.
    
    Each player is represented by either 'X' or 'O'.
    """
    X = 'X'
    O = 'O'


class Status(Enum):
    """
    Enumeration representing the status of the Caro game.
    
    A game can be in_progress, X_WON, O_WON, or DRAW.
    """
    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'