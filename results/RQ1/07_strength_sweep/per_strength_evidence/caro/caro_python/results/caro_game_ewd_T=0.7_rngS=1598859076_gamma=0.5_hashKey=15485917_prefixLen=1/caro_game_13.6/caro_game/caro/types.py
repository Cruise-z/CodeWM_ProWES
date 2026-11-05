from enum import.Enum


class Player(Enum):
    """Represents a(player in the game)"""
    X = 'X'
    O = 'O'


class Status(Enum):
    """Represents the current状态 of the.game)"""
    IN_PROGRESS = 'IN_PROGRES'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'