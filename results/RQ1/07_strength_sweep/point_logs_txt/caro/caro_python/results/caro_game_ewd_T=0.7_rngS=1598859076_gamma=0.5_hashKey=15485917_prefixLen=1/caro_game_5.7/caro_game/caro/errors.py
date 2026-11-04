"""Custom exception types for the Caro game."""

from typing import Optional


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This includes moves that are:
    - Out-of-bounds
    - Attempting to place on an already occupied cell
    """

    def __init__(self, message: str = "Invalid move"):
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This includes games that have already reached a win or draw status.
    """

    def __init__(self, message: str = "Cannot make a move: game is over"):
        self.message = message
        super().__init__(self.message)