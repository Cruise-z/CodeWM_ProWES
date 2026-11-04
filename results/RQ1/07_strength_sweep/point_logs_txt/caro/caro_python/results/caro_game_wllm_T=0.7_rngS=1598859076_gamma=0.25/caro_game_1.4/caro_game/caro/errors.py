"""Exception types for Caro game errors."""

from typing import NoReturn


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This occurs when:
    - The move is out of bounds
    - The cell is already occupied

    The message should be informative but tests rely only on the exception type.
    """

    def __init__(self, message: str = "Invalid move"):
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to move after the game has ended.

    This occurs when:
    - The game is already won (X_WON or O_WON)
    - The game is a draw (DRAW)

    Tests rely only on the exception type.
    """

    def __init__(self, message: str = "Game is over"):
        self.message = message
        super().__init__(self.message)