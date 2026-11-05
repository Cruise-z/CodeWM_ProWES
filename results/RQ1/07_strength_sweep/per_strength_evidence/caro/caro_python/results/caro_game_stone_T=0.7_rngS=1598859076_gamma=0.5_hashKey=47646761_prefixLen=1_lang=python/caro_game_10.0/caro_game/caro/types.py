"""
Enums for player and game status.

These enumerations constitute part of the public API and are exported
by caro/__init__.py. They must not import from engine or entrypoint modules.
"""

from enum import Enum


class Player(Enum):
    """
    Represents a player in the CaroGame.
    
    Each player is identified by either 'X' or 'O'.
    """
    X = 'X'
    O = 'O'


class Status(Enum):
    """
    Represents the current status of the CaroGame.
    
    - IN_PROGRESS: The game is actively being played.
    - X_WON: Player X has Won the game.
    - O_WON: Player O has Won the game.
    - DRAW: The game has Ended in a draw.
    """
    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'