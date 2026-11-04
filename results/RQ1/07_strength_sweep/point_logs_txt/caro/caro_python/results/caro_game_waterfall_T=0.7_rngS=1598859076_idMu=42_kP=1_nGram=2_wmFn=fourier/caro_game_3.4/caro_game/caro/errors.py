"""Custom exceptions for the Caro game."""

from typing import NoReturn


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This includes moves that are out-of-bounds or place a stone on an occupied cell.
    The message should be informative but tests rely only on the exception type.
    """

    def __init__(self, message: str = "Invalid move"):
        """Initialize the exception with an optional message.

        Args:
            message: An optional custom error message.
        """
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This happens when the current status is not IN_PROGRESS,
    indicating the game is either won or drawn.
    Tests rely on the exception type only.
    """

    def __init__(self, message: str = "Game is over"):
        """Initialize the exception with an optional message.

        Args:
            message: An optional custom error message.
        """
        self.message = message
        super().__init__(self.message)