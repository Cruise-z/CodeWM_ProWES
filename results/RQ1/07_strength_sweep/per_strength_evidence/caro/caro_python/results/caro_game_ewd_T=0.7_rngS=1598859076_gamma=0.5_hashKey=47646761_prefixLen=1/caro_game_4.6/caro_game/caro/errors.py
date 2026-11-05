"""Exception types for Caro game errors."""

from typing import NoReturn


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This includes moves that are out-of-bounds or occupy a non-empty cell.
    """

    def __init__(self, message: str = "Invalid move"):
        """Initialize the exception with an optional custom message.

        Args:
            message: An informative message describing the invalid move.
        """
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This includes moves made after a player has won or the game ended in a draw.
    """

    def __init__(self, message: str = "Game is over"):
        """Initialize the exception with an optional custom message.

        Args:
            message: An informative message indicating the game has ended.
        """
        self.message = message
        super().__init__(self.message)