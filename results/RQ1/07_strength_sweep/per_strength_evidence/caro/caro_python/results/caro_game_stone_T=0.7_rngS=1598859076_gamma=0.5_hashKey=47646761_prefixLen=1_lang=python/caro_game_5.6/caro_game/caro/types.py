"""
Enumeration types for the Caro game implementation.

This module defines the fundamental enumerations used throughout the Caro game,
including Player and Status, which represent the state and possible outcomes of the game.
"""

from enum import Enum


class Player(Enum):
    """
    Enumeration representing the players in the Caro game.
    
    Each player is represented by an enum value, with 'X' and 'O' being the
    standard players in a game of Go.
    """
    X = 'X'
    O = 'O'


class Status(Enum):
    """
    Enumeration representing the current status of the Caro game.
    
    These status values define possible states of the game, including whether
    it is in progress, has been won by one player, or ended in a draw.
    """
    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'