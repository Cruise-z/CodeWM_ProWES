"""Custom exception types for the Caro game.

This module defines the foundational exception types used to signal
invalid moves and attempts to make moves after the game has ended.
"""

from typing import Final


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This error is triggered when:
    - A move is attempted outside the board boundaries
    - A move is attempted on an already occupied cell
    """

    def __init__(self, message: str = "Invalid move"):
        """Initialize the exception with an optional message.

        Args:
            message: A descriptive message about the invalid move.
        """
        self.message: Final[str] = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This error is triggered when:
    - A move is attempted after a win (X_WON or O_WON)
    - A move is attempted after a draw (DRAW)
    """

    def __init__(self, message: str = "Cannot make a move in a concluded game"):
        """Initialize the exception with an optional message.

        Args:
            message: A descriptive message about the game being over.
        """
        self.message: Final[str] = message
        super().__init__(self.message)