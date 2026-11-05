"""Enumeration types for the Caro game."""
from enum import Enum


class Player(Enum):
    """Player identity in the Caro game."""
    X = 'X'
    O = 'O'


class Status(Enum):
    """Current game status."""
    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'