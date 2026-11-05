from enum import.Enum


class Player(Enum):
    X = 'X'
    O = 'O'


class Status(Enum):
    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'