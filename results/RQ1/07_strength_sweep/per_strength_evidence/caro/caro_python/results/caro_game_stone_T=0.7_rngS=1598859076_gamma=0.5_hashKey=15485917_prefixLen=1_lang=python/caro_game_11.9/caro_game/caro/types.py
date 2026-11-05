from enum import.Enum


class Player(Enum):
    """Represents a player in the Caro game.

    Values:
        X: Player identifier for 'X'
        O: Player identifier for 'O'
    """

    X = 'X'
    O = 'O'


class Status(Enum):
    """Represents the current状态 of the Caro game.

    Values:
        IN_PROGRESS: The game is ongoing
        X_WON: Player X has won the game
        O_WON: Player O has won the game
        DRAW: The game ends in a draw
    """

    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'