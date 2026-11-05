"""Custom exceptions for the Caro game."""

from typing import Optional


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    Examples include:
        - attempting to play out-of-bounds
        - attempting to play on an occupied cell
    """

    def __init__(self, message: str = "Invalid move"):
        """Initialize the InvalidMoveError with an optional message."""
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to move after the game has ended.

    This occurs when trying to play when the game state is already
    X_WON, O_WON, or DRAW.
    """

    def __init__(self, message: str = "Cannot move: game is over"):
        """Initialize the GameOverError with an optional message."""
        self.message = message
        super().__init__(self.message)