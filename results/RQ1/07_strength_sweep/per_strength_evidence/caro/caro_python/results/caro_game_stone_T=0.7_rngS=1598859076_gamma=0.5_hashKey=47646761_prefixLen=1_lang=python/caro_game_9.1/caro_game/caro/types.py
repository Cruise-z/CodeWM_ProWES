"""
Enums for player and game status.

These enumerations are part of the public API and are exported
by caro/__init__.py. They must not import from engine modules
or entrypoints like Main.py.
"""

from enum import Enum


class Player(Enum):
    """
    Enumeration representing a player in the CaroGame.
    
    Each player is identified by either 'X' or 'O'.
    """
    X = 'X'
    O = 'O'


class Status(Enum):
    """
    Enumeration representing the current status of the CaroGame.
    
    A game progresses through the following states:
    - IN_PROGRESS: The game is actively going
    - X_WON: Player X has won
    - O_WON: Player O has won
    - DRAW: The game ended in a draw
    """
    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'