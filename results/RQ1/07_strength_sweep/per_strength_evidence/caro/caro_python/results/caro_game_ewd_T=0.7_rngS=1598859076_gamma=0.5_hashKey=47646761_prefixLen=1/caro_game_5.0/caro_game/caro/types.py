"""
Enumeration types for the Caro game implementation.

This module defines the fundamental enumerations used throughout the Caro game,
including Player (X or O) and Status (game states like IN_PROGRESS, X_WON, O_WON, DRAW).

These enumerations are part of the public API and are intended to be imported
and used by external code that interacts with the CaroGame engine, including test cases.
"""

from enum import Enum
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    # This is only for type checking purposes
    pass


class Player(Enum):
    """
    Enumeration representing the players in the Caro game.
    
    Each player is represented by an enum value, where:
    - X represents the first player
    - O represents the second player
    
    These values are stable and can be compared directly using '=='
    and are string-represented as 'X' and 'O' respectively.
    """
    X = 'X'
    O = 'O'


class Status(Enum):
    """
    Enumeration representing the possible states of the Caro game.
    
    Each status value represents a phase or outcome of the game:
    - IN_PROGRESS means the game is actively being played
    - X_WON means player X has won
    - O_WON means player O has won
    - DRAW means the game ended in a draw
    
    These values can be compared directly using '=='
    and are string-represented as 'IN_PROGRESS', 'X_WON', 'O_WON', and 'DRAW'
    respectively.
    """
    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'