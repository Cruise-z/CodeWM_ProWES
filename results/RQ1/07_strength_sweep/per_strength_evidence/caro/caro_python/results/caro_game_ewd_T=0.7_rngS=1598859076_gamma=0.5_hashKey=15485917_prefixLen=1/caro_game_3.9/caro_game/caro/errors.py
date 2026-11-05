"""Custom exception types for the Caro game."""

from typing import Optional


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This includes moves that are out-of-bounds or place a stone on an occupied cell.
    """

    def __init__(self, message: str = "Invalid move"):
        """Initialize the exception with an optional message."""
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to move after the game has ended.

    This occurs when trying to make a move when the game status is not IN_PROGRESS.
    """

    def __init__(self, message: str = "Game is over"):
        """Initialize the exception with an optional message."""
        self.message = message
        super().__init__(self.message)