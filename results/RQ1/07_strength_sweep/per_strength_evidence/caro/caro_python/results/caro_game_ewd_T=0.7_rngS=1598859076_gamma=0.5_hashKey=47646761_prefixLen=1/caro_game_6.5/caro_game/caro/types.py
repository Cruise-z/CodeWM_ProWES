"""
Enumeration types for the Caro game implementation.

This module contains the fundamental enumerations used throughout the Caro game:
Player (X/O) and Status (IN_PROGRESS, X_WON, O_WON, DRAW).
These are pure data types with no behavior and are intended to be
imported and used by clients of the library.

Classes:
    Player: An enumeration representing the two players in the game.
    Status: An enumeration representing the possible states of the game.
"""

from enum import Enum


class Player(Enum):
    """
    Enumeration representing the players in a Caro game.
    
    Each player is represented by either 'X' or 'O'.
    These values are stable and can be relied upon for equality checks.
    String representation is provided for convenience.
    """
    X = 'X'
    O = 'O'


class Status(Enum):
    """
    Enumeration representing the possible states of a Caro game.
    
    These represent all possible outcomes of the game:
    - IN_PROGRESS: The game is still being played.
    - X_WON: Player X has won the game.
    - O_WON: Player O has won the game.
    - DRAW: The game has reached a draw state.
    """
    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'