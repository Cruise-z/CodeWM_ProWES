"""Enumerations for Caro game players and status."""

## caro/types.py
from enum import Enum

class Player(Enum):
    """Enumeration for game players."""
    X = 'X'
    O = 'O'


class Status(Enum):
    """Enumeration for game statuses."""
    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'