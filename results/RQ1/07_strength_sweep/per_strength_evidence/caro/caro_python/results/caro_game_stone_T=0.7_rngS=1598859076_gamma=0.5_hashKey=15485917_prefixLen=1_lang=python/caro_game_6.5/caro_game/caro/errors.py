"""Custom exception types for the Caro game."""

from typing import Optional


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This error is triggered when:
    - The move is outside the board boundaries.
    - The target cell is already occupied.

    The message must be informative but tests rely only on the exception type.
    """

    def __init__(self, message: str = "Invalid move"):
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This error is triggered when:
    - A move is attempted while the game status is not IN_PROGRESS.
    - This typically happens after a win or draw has been declared.

    Tests rely only on the exception type.
    """

    def __init__(self, message: str = "Game is over"):
        self.message = message
        super().__init__(self.message)