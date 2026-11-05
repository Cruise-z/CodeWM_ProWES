"""Exception types for Caro game validation and state management."""

from typing import Final


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This includes moves that are out-of-bounds or attempt to occupy a cell
    that is already filled.
    """

    def __init__(self, message: str = "Invalid move"):
        """Initialize the exception with an optional custom message."""
        self.message: Final[str] = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This occurs when trying to play a move in a game that has already
    been won or drawn.
    """

    def __init__(self, message: str = "Game is over"):
        """Initialize the exception with an optional custom message."""
        self.message: Final[str] = message
        super().__init__(self.message)