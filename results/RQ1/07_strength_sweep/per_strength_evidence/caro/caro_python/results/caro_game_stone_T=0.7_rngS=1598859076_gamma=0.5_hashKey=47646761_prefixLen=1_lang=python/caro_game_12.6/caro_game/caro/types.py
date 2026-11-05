"""
Enums for player identifiers and game status.

This module provides the fundamental enumerations used across the Caro Game
implementation:
- Player: representing active participants (X or O)
- Status: representing current game condition (in progression, win, or draw)
"""

from enum import Enum

class Player(str, Enum):
    """
    Enumeration for game players.

    Each player is represented as a string identifier.
    """
    X = "X"
    O = "O"

class Status(Enum):
    """
    Enumeration for game statuses.

    Represents the current condition of the Caro Game.
    """
    IN_PROGRESS = "IN_progress"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"