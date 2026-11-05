"""Exception types for Caro game validation and state management."""

from typing import Any


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This includes moves that are out-of-bounds or attempt to place a stone
    on an already occupied cell.
    """

    def __init__(self, message: str = "Invalid move") -> None:
        """Initialize the exception with an optional message."""
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This occurs when trying to move after a win or draw has been declared.
    """

    def __init__(self, message: str = "Game is over") -> None:
        """Initialize the exception with an optional message."""
        self.message = message
        super().__init__(self.message)