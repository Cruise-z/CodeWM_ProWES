"""Custom exceptions for the Caro game implementation."""

from typing import Final


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This occurs when:
    - The move coordinates are out of bounds
    - The target cell is already occupied

    The message should be informative but tests rely only on the exception type.
    """

    def __init__(self, message: str = "Invalid move"):
        """Initialize the exception with an optional message."""
        self.message: Final[str] = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This occurs when trying to move after a win or draw has been detected.
    Tests rely only on the exception type.
    """

    def __init__(self, message: str = "Game over: cannot make additional moves"):
        """Initialize the exception with an optional message."""
        self.message: Final[str] = message
        super().__init__(self.message)