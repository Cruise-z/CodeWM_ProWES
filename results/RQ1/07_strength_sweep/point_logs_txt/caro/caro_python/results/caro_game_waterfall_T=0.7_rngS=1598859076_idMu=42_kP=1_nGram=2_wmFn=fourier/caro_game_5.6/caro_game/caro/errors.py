"""Custom exceptions for Caro game."""

from typing import Final


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This happens when:
    - The move is out of bounds
    - The target cell is already occupied

    The message should be informative but tests rely only on the exception type.
    """

    def __init__(self, message: str = "Invalid move"):
        """Initialize the exception with an optional message.

        Args:
            message: The error message describing the invalid move.
        """
        self.message: Final[str] = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This happens when:
    - The game is already won (by either player)
    - The game ended in a draw

    Tests rely only on the exception type, not on the message.
    """

    def __init__(self, message: str = "Game is over"):
        """Initialize the exception with an optional message.

        Args:
            message: The error message describing that the game is over.
        """
        self.message: Final[str] = message
        super().__init__(self.message)