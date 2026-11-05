"""Custom exceptions for Caro game."""

from typing import Final


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This happens when:
    - The move is out of bounds
    - The target cell is occupied

    The message should be informative but tests rely only on the exception type.
    """

    def __init__(self, message: str = "Invalid move"):
        """Initialize the exception with an optional message.

        Args:
            message: An optional descriptive message for the error.
        """
        self.message: Final[str] = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to move after the game has ended.

    This happens when:
    - The game status is X_WON, O_WON, or DRAW

    Tests rely on the exception type, not the message.
    """

    def __init__(self, message: str = "Game is over"):
        """Initialize the exception with an optional message.

        Args:
            message: An optional descriptive message for the error.
        """
        self.message: Final[str] = message
        super().__init__(self.message)