"""
Enums for player and game status.

These enumerations constitute part of the publicAPI and are exported
by caro/__init__.py. They must not import from engine or entrypoint modules.
"""

from enum import Enum


class Player(Enum):
    """
    Enumeration for game players.
    
    Each player is represented as a constant with value 'X' or 'O'.
    """
    X = 'X'
    O = 'O'


class Status(Enum):
    """
    Enumeration for game status.
    
    Represents the current phase or outcome of the CaroGame.
    """
    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'