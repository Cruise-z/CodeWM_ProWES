"""Exception types for Caro game validation and state management."""

from typing import Final


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This includes moves that are out-of-bounds or attempt to occupy
    a non-empty cell.
    """

    def __init__(self, message: str = "Invalid move"):
        """Initialize the exception with an optional custom message."""
        self.message: Final[str] = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This applies when the game status is X_WON, O_WON, or DRAW.
    """

    def __init__(self, message: str = "Cannot move: game is over"):
        """Initialize the exception with an optional custom message."""
        self.message: Final[str] = message
        super().__init__(self.message)