"""Enumerations for Caro game players and status"""

## caro/types.py
from enum import Enum

class Player(Enum):
    """Enumeration representing the players in Caro game"""
    X = 'X'
    O = 'O'

class Status(Enum):
    """Enumeration representing the status of Caro game"""
    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'