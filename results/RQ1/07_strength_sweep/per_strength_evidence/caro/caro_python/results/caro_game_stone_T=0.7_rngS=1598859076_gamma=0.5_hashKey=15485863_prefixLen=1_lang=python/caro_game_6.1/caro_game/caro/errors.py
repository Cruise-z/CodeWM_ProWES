"""Custom exception classes for Caro game errors."""

from typing import Final


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This occurs when:
    - The move is out of bounds
    - The cell is already occupied
    """
    def __init__(self, message: str = "Invalid move"):
        """Initialize the InvalidMoveError with an optional custom message."""
        self.message: Final[str] = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This occurs when:
    - The game is already in progress
    - A player has won
    - The game is a draw
    """
    def __init__(self, message: str = "Game is over"):
        """Initialize the GameOverError with an optional custom message."""
        self.message: Final[str] = message
        super().__init__(self.message)