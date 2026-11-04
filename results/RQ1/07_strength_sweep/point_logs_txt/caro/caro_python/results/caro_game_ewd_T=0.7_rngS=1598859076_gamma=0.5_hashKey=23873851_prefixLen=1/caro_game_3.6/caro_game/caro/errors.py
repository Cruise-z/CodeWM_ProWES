"""Custom exceptions for the Caro game."""

from typing import Optional


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    Examples include:
    - Moving outside the bounds of the board.
    - Placing a stone on an already occupied cell.

    The message must be informative but tests rely only on type.
    """

    def __init__(self, message: str = "Invalid move"):
        """Initialize the exception with an optional message."""
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to move after the game has ended.

    This occurs when trying to make a move in a game that is already over,
    either due to a win or a draw.
    Tests rely on type.
    """

    def __init__(self, message: str = "Game is over"):
        """Initialize the exception with an optional message."""
        self.message = message
        super().__init__(self.message)