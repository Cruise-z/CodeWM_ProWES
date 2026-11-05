"""Custom exception types for the Caro game.

These exceptions are raised when move validations fail or when trying to make
a move on a concluded game.
"""

from typing import Optional


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This includes out-of-bound moves and moves on occupied cells.
    """

    def __init__(self, message: str = "Invalid move"):
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when trying to make a move after the game has ended.

    This applies when status is X_WON, O_WON, or DRAW.
    """

    def __init__(self, message: str = "Cannot make a move: game is over"):
        self.message = message
        super().__init__(self.message)