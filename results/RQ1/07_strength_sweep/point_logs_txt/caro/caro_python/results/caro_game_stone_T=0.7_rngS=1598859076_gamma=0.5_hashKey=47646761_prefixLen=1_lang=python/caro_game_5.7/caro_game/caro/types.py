"""
Enumeration types for the Caro game implementation.

This module contains the fundamental enumerations used throughout the Caro game,
including Player and Status, which define the possible states and values in the game.
"""

from enum import Enum


class Player(Enum):
    """
    Enumeration representing the players in the Caro game.
    
    Each player is represented by an enum value, with 'X' and 'O' being the
    standard players in a Caro (Gomoku) game.
    """
    X = 'X'
    O = 'O'


class Status(Enum):
    """
    Enumeration representing the possible states of the Caro game.
    
    These status values indicate the current condition of the game,
    whether it's in progress, ended in a win for X, ended in a win for O,
    or ended in a draw.
    """
    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'