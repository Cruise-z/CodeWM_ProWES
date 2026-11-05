"""
Enums for player identifiers and game status.

This module contains the Player and Status enumerations which
are central to representing game state and participant identities.
"""

from enum import Enum

class Player(Enum):
    """
    Enumeration for player identifiers.
    
    Each player is represented by either 'X' or 'O'.
    These enums are stable and equality checks are the primary usage.
    String representation is provided for informative debugging.
    """
    X = 'X'
    O = 'O'

class Status(Enum):
    """
    Enumeration for game status indicators.
    
    Represents the current phase or outcome of the CaroGame.
    """
    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'