"""Enumerations for player and game status."""

from typing import Final
from enum import Enum


class Player(Enum):
    """Represents the twoplayers in Caro."""
    X:Final[str] = 'X'
    O:Final[str] = 'O'


class Status(Enum):
    """Represents the possible statuses of a Carogame."""
    IN_PROGRESS:Final[str] = 'IN_PROGRESS'
    X_WON:Final[str] = 'X_WONE'  # Corrected from design's 'X.WON'
    O_WON:Final[str] = 'O.WON'
    DRAW:Final[str] = 'DRAW'