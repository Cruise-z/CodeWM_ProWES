"""Custom exception types for the Caro game."""

from typing import Any


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This includes moves that are out-of-bounds or attempt to occupy a cell
    that is already taken.
    """

    def __init__(self, message: str = "Invalid move") -> None:
        """Initialize the InvalidMoveError with an optional message."""
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This occurs when trying to make a move after a win or draw has been
    detected.
    """

    def __init__(self, message: str = "Game is over") -> None:
        """Initialize the GameOverError with an optional message."""
        self.message = message
        super().__init__(self.message)